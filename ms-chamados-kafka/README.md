# MS-AV-03 — Sistema de Gerenciamento de Chamados (Microsserviços + Kafka)

Java 17, Spring Boot 3.3, Spring Kafka, Spring Cloud Config, H2 (um banco por serviço).

| Módulo | Porta | Função |
|---|---|---|
| `config-server` | 8888 | Configurações centralizadas (porta, Kafka, H2) em `config-server/src/main/resources/configs/` |
| `ticket-service` | 8081 | Recebe o chamado, grava, mantém histórico e publica no Kafka |
| `technical-service` | 8082 | Consome `chamado-tecnico` |
| `financial-service` | 8083 | Consome `chamado-financeiro` |

Mensagem Kafka (JSON): `{"id": 1, "nomeCliente": "...", "descricao": "..."}`

## Como rodar

Ordem importa: Kafka -> config-server -> demais serviços.

```bash
docker compose up -d                                  # Kafka em localhost:9092
cd config-server    && mvn spring-boot:run            # terminal 1
cd ticket-service   && mvn spring-boot:run            # terminal 2
cd technical-service && mvn spring-boot:run           # terminal 3
cd financial-service && mvn spring-boot:run           # terminal 4
```

Console H2 de cada serviço: `http://localhost:{porta}/h2-console` (JDBC URL `jdbc:h2:mem:ticketdb`, `technicaldb` ou `financialdb`, user `sa`, senha vazia).

## Testando

```bash
# abrir chamado técnico
curl -X POST localhost:8081/api/chamados -H "Content-Type: application/json" -d '{
  "nomeCliente":"Maria","email":"maria@email.com","telefone":"11999999999",
  "categoria":"TECNICO","descricao":"Internet lenta desde ontem"}'

# abrir chamado financeiro
curl -X POST localhost:8081/api/chamados -H "Content-Type: application/json" -d '{
  "nomeCliente":"Joao","email":"joao@email.com","telefone":"11888888888",
  "categoria":"FINANCEIRO","descricao":"Cobranca duplicada na fatura"}'

curl localhost:8081/api/chamados
curl localhost:8081/api/chamados/1
curl localhost:8081/api/chamados/1/historico

# serviço técnico (id 1 veio da fila)
curl localhost:8082/api/chamados/tecnico
curl -X PUT localhost:8082/api/chamados/tecnico/1 -H "Content-Type: application/json" -d '{
  "tipoConexao":"FIBRA","velocidadeContratada":500,"velocidadeInformada":80,
  "possuiSinal":true,"enderecoInstalacao":"Rua A, 123","necessitaVisita":true}'

# serviço financeiro (id 2 veio da fila)
curl localhost:8083/api/chamados/financeiro
curl -X PUT localhost:8083/api/chamados/financeiro/2 -H "Content-Type: application/json" -d '{
  "numeroFatura":"FT-2026-001","valorFatura":129.90,"dataVencimento":"2026-12-10",
  "dataPagamento":"2026-12-09","formaPagamento":"PIX"}'
```

## Decisões

- **Histórico:** tabela `chamado_historico` no ticket-service com eventos (abertura e encaminhamento para a fila).
- **Config Server:** perfil `native`, arquivos `.yml` no classpath do próprio config-server, sem Git externo.
- **Consumers:** só `id`, `nomeCliente` e `descricao` são preenchidos pela mensagem; o resto vem via `PUT`. O consumer ignora `id` repetido.

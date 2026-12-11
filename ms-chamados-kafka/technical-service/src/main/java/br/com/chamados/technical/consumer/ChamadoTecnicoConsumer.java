package br.com.chamados.technical.consumer;

import br.com.chamados.technical.dto.ChamadoMessage;
import br.com.chamados.technical.model.ChamadoTecnico;
import br.com.chamados.technical.repository.ChamadoTecnicoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChamadoTecnicoConsumer {

    private final ChamadoTecnicoRepository repository;

    @KafkaListener(topics = "chamado-tecnico", groupId = "technical-service")
    public void consumir(ChamadoMessage msg) {
        log.info("Chamado técnico recebido: {}", msg);
        if (repository.existsById(msg.id())) {
            return; // evita duplicar caso a mensagem seja reentregue
        }
        ChamadoTecnico c = new ChamadoTecnico();
        c.setId(msg.id());
        c.setNomeCliente(msg.nomeCliente());
        c.setDescricao(msg.descricao());
        repository.save(c);
    }
}

package br.com.chamados.financial.consumer;

import br.com.chamados.financial.dto.ChamadoMessage;
import br.com.chamados.financial.model.ChamadoFinanceiro;
import br.com.chamados.financial.repository.ChamadoFinanceiroRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ChamadoFinanceiroConsumer {

    private final ChamadoFinanceiroRepository repository;

    @KafkaListener(topics = "chamado-financeiro", groupId = "financial-service")
    public void consumir(ChamadoMessage msg) {
        log.info("Chamado financeiro recebido: {}", msg);
        if (repository.existsById(msg.id())) {
            return; // evita duplicar caso a mensagem seja reentregue
        }
        ChamadoFinanceiro c = new ChamadoFinanceiro();
        c.setId(msg.id());
        c.setNomeCliente(msg.nomeCliente());
        c.setDescricao(msg.descricao());
        repository.save(c);
    }
}

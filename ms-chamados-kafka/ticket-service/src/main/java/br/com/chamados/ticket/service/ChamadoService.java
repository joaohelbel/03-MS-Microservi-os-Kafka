package br.com.chamados.ticket.service;

import br.com.chamados.ticket.config.KafkaTopicsConfig;
import br.com.chamados.ticket.dto.ChamadoMessage;
import br.com.chamados.ticket.dto.ChamadoRequest;
import br.com.chamados.ticket.model.Categoria;
import br.com.chamados.ticket.model.Chamado;
import br.com.chamados.ticket.model.ChamadoHistorico;
import br.com.chamados.ticket.model.Status;
import br.com.chamados.ticket.repository.ChamadoHistoricoRepository;
import br.com.chamados.ticket.repository.ChamadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final ChamadoHistoricoRepository historicoRepository;
    private final KafkaTemplate<String, ChamadoMessage> kafkaTemplate;

    @Transactional
    public Chamado abrir(ChamadoRequest req) {
        Chamado c = new Chamado();
        c.setNomeCliente(req.nomeCliente());
        c.setEmail(req.email());
        c.setTelefone(req.telefone());
        c.setCategoria(req.categoria());
        c.setDescricao(req.descricao());
        c.setStatus(Status.ABERTO);
        c.setDataAbertura(LocalDateTime.now());
        c = chamadoRepository.save(c);
        historicoRepository.save(new ChamadoHistorico(c.getId(), "Chamado aberto (" + c.getCategoria() + ")"));

        String topico = c.getCategoria() == Categoria.TECNICO
                ? KafkaTopicsConfig.TOPICO_TECNICO
                : KafkaTopicsConfig.TOPICO_FINANCEIRO;
        kafkaTemplate.send(topico, String.valueOf(c.getId()),
                new ChamadoMessage(c.getId(), c.getNomeCliente(), c.getDescricao()));
        historicoRepository.save(new ChamadoHistorico(c.getId(), "Encaminhado para a fila " + topico));
        return c;
    }

    public Chamado buscar(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado: " + id));
    }

    public List<Chamado> listar() {
        return chamadoRepository.findAll();
    }

    public List<ChamadoHistorico> historico(Long id) {
        buscar(id);
        return historicoRepository.findByChamadoIdOrderByDataEventoAsc(id);
    }
}

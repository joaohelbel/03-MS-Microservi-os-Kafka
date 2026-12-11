package br.com.chamados.ticket.repository;

import br.com.chamados.ticket.model.ChamadoHistorico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoHistoricoRepository extends JpaRepository<ChamadoHistorico, Long> {
    List<ChamadoHistorico> findByChamadoIdOrderByDataEventoAsc(Long chamadoId);
}

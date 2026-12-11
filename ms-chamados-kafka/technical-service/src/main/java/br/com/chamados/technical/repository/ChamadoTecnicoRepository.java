package br.com.chamados.technical.repository;

import br.com.chamados.technical.model.ChamadoTecnico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoTecnicoRepository extends JpaRepository<ChamadoTecnico, Long> {
}

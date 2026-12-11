package br.com.chamados.financial.repository;

import br.com.chamados.financial.model.ChamadoFinanceiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoFinanceiroRepository extends JpaRepository<ChamadoFinanceiro, Long> {
}

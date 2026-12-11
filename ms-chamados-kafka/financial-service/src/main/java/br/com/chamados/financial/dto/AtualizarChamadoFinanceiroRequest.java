package br.com.chamados.financial.dto;

import br.com.chamados.financial.model.FormaPagamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AtualizarChamadoFinanceiroRequest(
        String numeroFatura,
        BigDecimal valorFatura,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        FormaPagamento formaPagamento) {
}

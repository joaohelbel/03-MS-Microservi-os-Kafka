package br.com.chamados.financial.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ChamadoFinanceiro {

    // id vem do ticket-service (mensagem do Kafka), por isso não é gerado aqui
    @Id
    private Long id;

    private String nomeCliente;

    @Column(length = 2000)
    private String descricao;

    private String numeroFatura;
    private BigDecimal valorFatura;
    private LocalDate dataVencimento;
    private LocalDate dataPagamento;

    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;
}

package br.com.chamados.technical.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ChamadoTecnico {

    // id vem do ticket-service (mensagem do Kafka), por isso não é gerado aqui
    @Id
    private Long id;

    private String nomeCliente;

    @Column(length = 2000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private TipoConexao tipoConexao;

    private Integer velocidadeContratada;
    private Integer velocidadeInformada;
    private Boolean possuiSinal;
    private String enderecoInstalacao;
    private Boolean necessitaVisita;
}

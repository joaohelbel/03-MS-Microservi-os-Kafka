package br.com.chamados.ticket.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCliente;
    private String email;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    @Column(length = 2000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime dataAbertura;
}

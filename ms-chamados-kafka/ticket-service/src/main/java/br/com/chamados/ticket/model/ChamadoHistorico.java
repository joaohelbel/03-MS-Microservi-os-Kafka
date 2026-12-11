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
public class ChamadoHistorico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long chamadoId;
    private String evento;
    private LocalDateTime dataEvento;

    public ChamadoHistorico(Long chamadoId, String evento) {
        this.chamadoId = chamadoId;
        this.evento = evento;
        this.dataEvento = LocalDateTime.now();
    }
}

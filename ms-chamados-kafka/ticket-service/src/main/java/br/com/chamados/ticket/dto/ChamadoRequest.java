package br.com.chamados.ticket.dto;

import br.com.chamados.ticket.model.Categoria;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequest(
        @NotBlank String nomeCliente,
        @NotBlank @Email String email,
        String telefone,
        @NotNull Categoria categoria,
        @NotBlank String descricao) {
}

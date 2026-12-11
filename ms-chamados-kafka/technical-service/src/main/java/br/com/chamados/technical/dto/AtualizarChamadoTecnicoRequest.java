package br.com.chamados.technical.dto;

import br.com.chamados.technical.model.TipoConexao;

public record AtualizarChamadoTecnicoRequest(
        TipoConexao tipoConexao,
        Integer velocidadeContratada,
        Integer velocidadeInformada,
        Boolean possuiSinal,
        String enderecoInstalacao,
        Boolean necessitaVisita) {
}

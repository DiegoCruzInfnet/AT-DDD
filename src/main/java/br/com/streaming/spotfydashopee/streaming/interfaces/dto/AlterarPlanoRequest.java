package br.com.streaming.spotfydashopee.streaming.interfaces.dto;

import br.com.streaming.spotfydashopee.streaming.domain.conta.TipoDePlano;

public record AlterarPlanoRequest(
        TipoDePlano novoPlano
) {}
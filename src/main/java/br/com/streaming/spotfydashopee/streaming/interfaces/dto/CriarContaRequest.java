package br.com.streaming.spotfydashopee.streaming.interfaces.dto;

import java.time.LocalDate;

public record CriarContaRequest(
        String nome,
        String email,
        String senha,
        String numeroCartao,
        String nomeTitularCartao,
        LocalDate validadeCartao,
        String cvv
) {}
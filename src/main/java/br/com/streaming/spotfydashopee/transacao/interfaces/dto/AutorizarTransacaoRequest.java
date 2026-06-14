package br.com.streaming.spotfydashopee.transacao.interfaces.dto;

import java.math.BigDecimal;

public record AutorizarTransacaoRequest(
        BigDecimal valor,
        String comerciante,
        Long contaId
) {}
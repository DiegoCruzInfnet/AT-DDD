package br.com.streaming.spotfydashopee.transacao.domain.transacao;

public interface VerificacaoContaPort {
    boolean cartaoEstaAtivo(Long contaId);
}
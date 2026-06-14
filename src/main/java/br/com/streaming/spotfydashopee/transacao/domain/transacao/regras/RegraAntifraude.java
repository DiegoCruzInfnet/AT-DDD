package br.com.streaming.spotfydashopee.transacao.domain.transacao.regras;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;

import java.util.List;

public interface RegraAntifraude {
    boolean violar(Transacao transacao, boolean cartaoAtivo, List<Transacao> transacoesRecentes);
    String getMotivo();
}
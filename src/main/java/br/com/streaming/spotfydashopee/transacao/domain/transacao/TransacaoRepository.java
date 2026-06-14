package br.com.streaming.spotfydashopee.transacao.domain.transacao;

import java.util.List;

public interface TransacaoRepository {
    Transacao salvar(Transacao transacao);
    List<Transacao> buscarPorContaId(Long contaId);
    List<Transacao> buscarRecentes(Long contaId);
}
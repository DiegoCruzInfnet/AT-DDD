package br.com.streaming.spotfydashopee.transacao.domain.transacao.regras;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CartaoInativoRegra implements RegraAntifraude {
    @Override
    public boolean violar(Transacao transacao, boolean cartaoAtivo, List<Transacao> recentes) {
        return !cartaoAtivo;
    }
    @Override
    public String getMotivo() {
        return "Cartão não ativo";
    }
}
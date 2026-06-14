package br.com.streaming.spotfydashopee.transacao.application;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.TransacaoRepository;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.VerificacaoContaPort;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.regras.RegraAntifraude;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorizarTransacaoService {

    private final VerificacaoContaPort verificacaoContaPort;
    private final TransacaoRepository transacaoRepository;
    private final List<RegraAntifraude> regras;

    public AutorizarTransacaoService(VerificacaoContaPort verificacaoContaPort,
                                     TransacaoRepository transacaoRepository,
                                     List<RegraAntifraude> regras) {
        this.verificacaoContaPort = verificacaoContaPort;
        this.transacaoRepository = transacaoRepository;
        this.regras = regras;
    }

    public Transacao autorizar(Transacao transacao) {
        boolean cartaoAtivo = verificacaoContaPort.cartaoEstaAtivo(transacao.getContaId());
        List<Transacao> recentes = transacaoRepository.buscarRecentes(transacao.getContaId());

        boolean violouAlgumaRegra = regras.stream()
                .anyMatch(regra -> regra.violar(transacao, cartaoAtivo, recentes));

        Transacao resultado = violouAlgumaRegra ? transacao.recusar() : transacao.aprovar();

        return transacaoRepository.salvar(resultado);
    }
}
package br.com.streaming.spotfydashopee.transacao.infrastructure.acl;

import br.com.streaming.spotfydashopee.streaming.domain.conta.ContaRepository;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.VerificacaoContaPort;
import org.springframework.stereotype.Component;

@Component
public class ContaAntifraudeAdapter implements VerificacaoContaPort {

    private final ContaRepository contaRepository;

    public ContaAntifraudeAdapter(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    @Override
    public boolean cartaoEstaAtivo(Long contaId) {
        return contaRepository.buscarPorId(contaId)
                .map(conta -> conta.cartaoEstaAtivo())
                .orElse(false);
    }
}
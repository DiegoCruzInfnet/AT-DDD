package br.com.streaming.spotfydashopee.streaming.application;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.domain.conta.ContaRepository;
import br.com.streaming.spotfydashopee.streaming.domain.conta.TipoDePlano;
import org.springframework.stereotype.Service;

@Service
public class AssinaturaService {

    private final ContaRepository contaRepository;

    public AssinaturaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public Conta alterarPlano(Long contaId, TipoDePlano novoPlano) {
        Conta conta = contaRepository.buscarPorId(contaId)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada: " + contaId));

        Conta contaAtualizada = conta.alterarPlano(novoPlano);

        return contaRepository.salvar(contaAtualizada);
    }
}
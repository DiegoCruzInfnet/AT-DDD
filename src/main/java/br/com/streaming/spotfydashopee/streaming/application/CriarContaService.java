package br.com.streaming.spotfydashopee.streaming.application;

import br.com.streaming.spotfydashopee.streaming.domain.conta.*;
import br.com.streaming.spotfydashopee.streaming.domain.conta.vo.CartaoDeCredito;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.CriarContaRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CriarContaService {

    private final ContaRepository contaRepository;

    public CriarContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public Conta criar(CriarContaRequest request) {

        CartaoDeCredito cartao = new CartaoDeCredito(
                request.nomeTitularCartao(),
                request.numeroCartao(),
                request.validadeCartao(),
                request.cvv(),
                true // cartão começa ativo
        );
        if (!cartao.isValido()) {
            throw new IllegalArgumentException("Cartão de crédito inválido");
        }

        Assinatura assinaturaFree = new Assinatura(
                0L,
                TipoDePlano.FREE,
                LocalDate.now(),
                null, // plano FREE nao expira
                StatusAssinatura.ATIVA
        );

        Conta conta = new Conta(
                null,
                request.nome(),
                request.email(),
                request.senha(),
                StatusConta.ATIVA,
                cartao,
                assinaturaFree
        );

        return contaRepository.salvar(conta);

    }
}
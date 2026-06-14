package br.com.streaming.spotfydashopee.streaming.domain.conta;

import java.util.Optional;

public interface ContaRepository {
    Conta salvar(Conta conta);
    Optional<Conta> buscarPorId(Long id);
    Optional<Conta> buscarPorEmail(String email);
}
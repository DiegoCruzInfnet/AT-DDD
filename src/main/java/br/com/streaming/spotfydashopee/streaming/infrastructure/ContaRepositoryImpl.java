package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.domain.conta.ContaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ContaRepositoryImpl implements ContaRepository {

    private final ContaJpaRepository jpaRepository;

    public ContaRepositoryImpl(ContaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Conta salvar(Conta conta) {
        ContaEntity salva = jpaRepository.save(ContaEntity.fromDomain(conta));
        return salva.toDomain();
    }

    @Override
    public Optional<Conta> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(ContaEntity::toDomain);
    }

    @Override
    public Optional<Conta> buscarPorEmail(String email) {
        return jpaRepository.findByEmail(email).map(ContaEntity::toDomain);
    }
}
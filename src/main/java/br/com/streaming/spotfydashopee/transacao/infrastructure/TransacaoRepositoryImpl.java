package br.com.streaming.spotfydashopee.transacao.infrastructure;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.TransacaoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TransacaoRepositoryImpl implements TransacaoRepository {

    private final TransacaoJpaRepository jpaRepository;
    private final TransacaoRedisRepository redisRepository;

    public TransacaoRepositoryImpl(TransacaoJpaRepository jpaRepository,
                                   TransacaoRedisRepository redisRepository) {
        this.jpaRepository = jpaRepository;
        this.redisRepository = redisRepository;
    }

    @Override
    public Transacao salvar(Transacao transacao) {
        TransacaoEntity salva = jpaRepository.save(TransacaoEntity.fromDomain(transacao));
        Transacao transacaoSalva = salva.toDomain();
        redisRepository.salvar(transacaoSalva);
        return transacaoSalva;
    }

    @Override
    public List<Transacao> buscarPorContaId(Long contaId) {
        return jpaRepository.findByContaId(contaId)
                .stream()
                .map(TransacaoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Transacao> buscarRecentes(Long contaId) {
        return redisRepository.buscarRecentes(contaId);
    }
}
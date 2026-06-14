package br.com.streaming.spotfydashopee.transacao.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacaoJpaRepository extends JpaRepository<TransacaoEntity, Long> {
    List<TransacaoEntity> findByContaId(Long contaId);
}
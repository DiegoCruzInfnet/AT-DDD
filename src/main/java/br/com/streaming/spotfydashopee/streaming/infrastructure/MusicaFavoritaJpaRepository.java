package br.com.streaming.spotfydashopee.streaming.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaFavoritaJpaRepository extends JpaRepository<MusicaFavoritaEntity, Long> {
    List<MusicaFavoritaEntity> findByContaId(Long contaId);
}
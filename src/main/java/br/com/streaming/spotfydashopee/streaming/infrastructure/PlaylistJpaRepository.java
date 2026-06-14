package br.com.streaming.spotfydashopee.streaming.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistJpaRepository extends JpaRepository<PlaylistEntity, Long> {
    List<PlaylistEntity> findByContaId(Long contaId);
}
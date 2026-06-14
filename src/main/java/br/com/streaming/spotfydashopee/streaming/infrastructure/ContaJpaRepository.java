package br.com.streaming.spotfydashopee.streaming.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ContaJpaRepository extends JpaRepository<ContaEntity, Long> {
    Optional<ContaEntity> findByEmail(String email);
}
package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.playlist.Playlist;
import br.com.streaming.spotfydashopee.streaming.domain.playlist.PlaylistRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PlaylistRepositoryImpl implements PlaylistRepository {

    private final PlaylistJpaRepository jpaRepository;

    public PlaylistRepositoryImpl(PlaylistJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Playlist salvar(Playlist playlist) {
        PlaylistEntity salva = jpaRepository.save(PlaylistEntity.fromDomain(playlist));
        return salva.toDomain();
    }

    @Override
    public Optional<Playlist> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(PlaylistEntity::toDomain);
    }

    @Override
    public List<Playlist> buscarPorContaId(Long contaId) {
        return jpaRepository.findByContaId(contaId)
                .stream()
                .map(PlaylistEntity::toDomain)
                .collect(Collectors.toList());
    }
}
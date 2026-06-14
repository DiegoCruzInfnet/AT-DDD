package br.com.streaming.spotfydashopee.streaming.domain.playlist;

import java.util.List;
import java.util.Optional;

public interface PlaylistRepository {
    Playlist salvar(Playlist playlist);
    Optional<Playlist> buscarPorId(Long id);
    List<Playlist> buscarPorContaId(Long contaId);
}
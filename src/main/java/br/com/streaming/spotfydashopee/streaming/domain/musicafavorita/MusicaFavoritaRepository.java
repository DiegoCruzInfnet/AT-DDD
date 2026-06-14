package br.com.streaming.spotfydashopee.streaming.domain.musicafavorita;

import java.util.List;

public interface MusicaFavoritaRepository {
    MusicaFavorita salvar(MusicaFavorita musicaFavorita);
    List<MusicaFavorita> buscarPorContaId(Long contaId);
    void remover(Long id);
}
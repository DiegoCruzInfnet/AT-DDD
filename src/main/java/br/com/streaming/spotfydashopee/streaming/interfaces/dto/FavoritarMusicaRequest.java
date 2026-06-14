package br.com.streaming.spotfydashopee.streaming.interfaces.dto;

public record FavoritarMusicaRequest(
        Long contaId,
        String nomeMusica,
        String artista
) {}
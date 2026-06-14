package br.com.streaming.spotfydashopee.streaming.interfaces.dto;

public record AdicionarMusicaPlaylistRequest(
        Long playlistId,
        String nomeMusica
) {}
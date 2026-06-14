package br.com.streaming.spotfydashopee.streaming.interfaces.dto;

public record CriarPlaylistRequest(
        Long contaId,
        String nome
) {}
package br.com.streaming.spotfydashopee.streaming.application;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.domain.conta.ContaRepository;
import br.com.streaming.spotfydashopee.streaming.domain.playlist.Playlist;
import br.com.streaming.spotfydashopee.streaming.domain.playlist.PlaylistRepository;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.AdicionarMusicaPlaylistRequest;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.CriarPlaylistRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;

@Service
public class PlaylistService {

    private final ContaRepository contaRepository;
    private final PlaylistRepository playlistRepository;

    public PlaylistService(ContaRepository contaRepository, PlaylistRepository playlistRepository) {
        this.contaRepository = contaRepository;
        this.playlistRepository = playlistRepository;
    }

    public Playlist criar(CriarPlaylistRequest request) {
        Conta conta = contaRepository.buscarPorId(request.contaId())
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada: " + request.contaId()));

        Playlist playlist = conta.criarPlaylist(request.nome());

        return playlistRepository.salvar(playlist);
    }

    public Playlist adicionarMusica(AdicionarMusicaPlaylistRequest request) {
        Playlist playlist = playlistRepository.buscarPorId(request.playlistId())
                .orElseThrow(() -> new IllegalArgumentException("Playlist não encontrada: " + request.playlistId()));

        playlist.adicionarMusica(request.nomeMusica());

        return playlistRepository.salvar(playlist);
    }
}
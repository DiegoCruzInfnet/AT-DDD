package br.com.streaming.spotfydashopee.streaming.application;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.domain.conta.ContaRepository;
import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavorita;
import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavoritaRepository;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.FavoritarMusicaRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FavoritarMusicaService {

    private final ContaRepository contaRepository;
    private final MusicaFavoritaRepository musicaFavoritaRepository;

    public FavoritarMusicaService(ContaRepository contaRepository, MusicaFavoritaRepository musicaFavoritaRepository) {
        this.contaRepository = contaRepository;
        this.musicaFavoritaRepository = musicaFavoritaRepository;
    }

    public MusicaFavorita favoritar(FavoritarMusicaRequest request) {
        Conta conta = contaRepository.buscarPorId(request.contaId())
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada: " + request.contaId()));

        MusicaFavorita musicaFavorita = conta.favoritarMusica(request.nomeMusica(), request.artista());

        return musicaFavoritaRepository.salvar(musicaFavorita);
    }
}
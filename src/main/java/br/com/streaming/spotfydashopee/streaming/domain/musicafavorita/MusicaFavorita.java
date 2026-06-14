package br.com.streaming.spotfydashopee.streaming.domain.musicafavorita;

import br.com.streaming.spotfydashopee.shared.domain.AggregateRoot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MusicaFavorita implements AggregateRoot {
    private Long id;
    private Long contaId;
    private String nomeMusica;
    private String artista;
    private LocalDateTime dataFavoritada;
}
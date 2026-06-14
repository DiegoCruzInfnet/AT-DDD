package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavorita;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "musicas_favoritas")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MusicaFavoritaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long contaId;
    private String nomeMusica;
    private String artista;
    private LocalDateTime dataFavoritada;

    public MusicaFavorita toDomain() {
        return new MusicaFavorita(id, contaId, nomeMusica, artista, dataFavoritada);
    }

    public static MusicaFavoritaEntity fromDomain(MusicaFavorita musicaFavorita) {
        return new MusicaFavoritaEntity(
                musicaFavorita.getId(),
                musicaFavorita.getContaId(),
                musicaFavorita.getNomeMusica(),
                musicaFavorita.getArtista(),
                musicaFavorita.getDataFavoritada()
        );
    }
}
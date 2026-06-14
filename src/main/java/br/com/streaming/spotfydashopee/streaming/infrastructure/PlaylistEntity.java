package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.playlist.Playlist;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "playlists")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PlaylistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long contaId;
    private String nome;

    @ElementCollection
    @CollectionTable(name = "playlist_musicas", joinColumns = @JoinColumn(name = "playlist_id"))
    @Column(name = "musica")
    private List<String> musicas;

    private LocalDateTime dataCriacao;

    public Playlist toDomain() {
        return new Playlist(id, contaId, nome, musicas, dataCriacao);
    }

    public static PlaylistEntity fromDomain(Playlist playlist) {
        return new PlaylistEntity(
                playlist.getId(),
                playlist.getContaId(),
                playlist.getNome(),
                playlist.getMusicas(),
                playlist.getDataCriacao()
        );
    }
}
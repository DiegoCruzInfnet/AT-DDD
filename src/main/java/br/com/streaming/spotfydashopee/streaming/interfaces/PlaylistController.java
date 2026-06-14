package br.com.streaming.spotfydashopee.streaming.interfaces;

import br.com.streaming.spotfydashopee.streaming.application.PlaylistService;
import br.com.streaming.spotfydashopee.streaming.domain.playlist.Playlist;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.AdicionarMusicaPlaylistRequest;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.CriarPlaylistRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping
    public ResponseEntity<Playlist> criar(@RequestBody CriarPlaylistRequest request) {
        Playlist playlist = playlistService.criar(request);
        return ResponseEntity.ok(playlist);
    }

    @PostMapping("/{playlistId}/musicas")
    public ResponseEntity<Playlist> adicionarMusica(@PathVariable Long playlistId, @RequestBody AdicionarMusicaPlaylistRequest request) {
        // Garantia: o playlistId da URL é a fonte da verdade
        var requestComId = new AdicionarMusicaPlaylistRequest(playlistId, request.nomeMusica());
        Playlist playlist = playlistService.adicionarMusica(requestComId);
        return ResponseEntity.ok(playlist);
    }
}
package br.com.streaming.spotfydashopee.streaming.interfaces;

import br.com.streaming.spotfydashopee.streaming.application.FavoritarMusicaService;
import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavorita;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.FavoritarMusicaRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/musicas-favoritas")
public class MusicaFavoritaController {

    private final FavoritarMusicaService favoritarMusicaService;

    public MusicaFavoritaController(FavoritarMusicaService favoritarMusicaService) {
        this.favoritarMusicaService = favoritarMusicaService;
    }

    @PostMapping
    public ResponseEntity<MusicaFavorita> favoritar(@RequestBody FavoritarMusicaRequest request) {
        MusicaFavorita musicaFavorita = favoritarMusicaService.favoritar(request);
        return ResponseEntity.ok(musicaFavorita);
    }
}
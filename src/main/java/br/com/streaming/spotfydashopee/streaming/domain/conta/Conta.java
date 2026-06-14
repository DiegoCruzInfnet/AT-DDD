package br.com.streaming.spotfydashopee.streaming.domain.conta;

import br.com.streaming.spotfydashopee.shared.domain.AggregateRoot;
import br.com.streaming.spotfydashopee.streaming.domain.conta.vo.CartaoDeCredito;
import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavorita;
import br.com.streaming.spotfydashopee.streaming.domain.playlist.Playlist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Conta implements AggregateRoot {
    private Long id;
    private String nome;
    private String email;
    private String senha;
    private StatusConta status;
    private CartaoDeCredito cartao;
    private Assinatura assinatura;

    public boolean cartaoEstaAtivo() {
        return this.cartao.isAtivo();
    }

    public Conta alterarPlano(TipoDePlano novoPlano) {
        Assinatura novaAssinatura = new Assinatura(
                this.assinatura.getId(),
                novoPlano,
                LocalDate.now(),
                null,
                StatusAssinatura.ATIVA
        );

        return new Conta(this.id, this.nome, this.email, this.senha, this.status, this.cartao, novaAssinatura);
    }

    public boolean isAtiva() {
        return this.status == StatusConta.ATIVA;
    }

    public MusicaFavorita favoritarMusica(String nomeMusica, String artista) {
        if (!isAtiva()) {
            throw new IllegalStateException("Conta inativa não pode favoritar músicas");
        }
        return new MusicaFavorita(null, this.id, nomeMusica, artista, LocalDateTime.now());
    }
    public Playlist criarPlaylist(String nome) {
        if (!isAtiva()) {
            throw new IllegalStateException("Conta inativa não pode criar playlist");
        }
        return new Playlist(null, this.id, nome, java.util.Collections.emptyList(), LocalDateTime.now());
    }

}

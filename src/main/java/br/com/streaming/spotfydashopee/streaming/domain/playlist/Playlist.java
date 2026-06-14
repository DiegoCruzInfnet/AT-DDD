package br.com.streaming.spotfydashopee.streaming.domain.playlist;

import br.com.streaming.spotfydashopee.shared.domain.AggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public class Playlist implements AggregateRoot {
    private Long id;
    private Long contaId;
    private String nome;
    private List<String> musicas;
    private LocalDateTime dataCriacao;

    public Playlist(Long id, Long contaId, String nome, List<String> musicas, LocalDateTime dataCriacao) {
        this.id = id;
        this.contaId = contaId;
        this.nome = nome;
        this.musicas = new ArrayList<>(musicas); //cria uma nova lista, add nova musica
        this.dataCriacao = dataCriacao;
    }

    public List<String> getMusicas() {
        return Collections.unmodifiableList(musicas); // Protege contra alteração externa - retorna somente-leitura da lista
    }

    public void adicionarMusica(String nomeMusica) {
        this.musicas.add(nomeMusica);
    }

    public void removerMusica(String nomeMusica) {
        this.musicas.remove(nomeMusica);
    }
}
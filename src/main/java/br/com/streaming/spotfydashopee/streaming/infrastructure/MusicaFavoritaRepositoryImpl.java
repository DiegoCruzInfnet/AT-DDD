package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavorita;
import br.com.streaming.spotfydashopee.streaming.domain.musicafavorita.MusicaFavoritaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class MusicaFavoritaRepositoryImpl implements MusicaFavoritaRepository {

    private final MusicaFavoritaJpaRepository jpaRepository;

    public MusicaFavoritaRepositoryImpl(MusicaFavoritaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public MusicaFavorita salvar(MusicaFavorita musicaFavorita) {
        MusicaFavoritaEntity salva = jpaRepository.save(MusicaFavoritaEntity.fromDomain(musicaFavorita));
        return salva.toDomain();
    }

    @Override
    public List<MusicaFavorita> buscarPorContaId(Long contaId) {
        return jpaRepository.findByContaId(contaId)
                .stream()
                .map(MusicaFavoritaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void remover(Long id) {
        jpaRepository.deleteById(id);
    }
}
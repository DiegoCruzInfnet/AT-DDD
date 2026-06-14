package br.com.streaming.spotfydashopee.transacao.infrastructure;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class TransacaoRedisRepository {

    private static final long JANELA_MS = 2 * 60 * 1000; // 2 minutos

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;


    public TransacaoRedisRepository(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
    }

    private String chave(Long contaId) {
        return "transacoes:recentes:" + contaId;
    }

    public void salvar(Transacao transacao) {
        try {
            String json = objectMapper.writeValueAsString(transacao);
            long agora = System.currentTimeMillis();
            String chave = chave(transacao.getContaId());

            //Rem transações antigas
            redisTemplate.opsForZSet().removeRangeByScore(chave, 0, agora - JANELA_MS);

            //Add nova transação com score = timestamp atual
            redisTemplate.opsForZSet().add(chave, json, agora);

            //Força a expiração da chave
            redisTemplate.expire(chave, java.time.Duration.ofMinutes(2));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar transação no Redis", e);
        }
    }

    public List<Transacao> buscarRecentes(Long contaId) {
        try {
            long agora = System.currentTimeMillis();
            String chave = chave(contaId);

            //Rem antigas antes de buscar
            redisTemplate.opsForZSet().removeRangeByScore(chave, 0, agora - JANELA_MS);

            Set<String> jsons = redisTemplate.opsForZSet().range(chave, 0, -1);

            if (jsons == null) return List.of();

            return jsons.stream()
                    .map(json -> {
                        try {
                            return objectMapper.readValue(json, Transacao.class);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar transações recentes no Redis", e);
        }
    }
}
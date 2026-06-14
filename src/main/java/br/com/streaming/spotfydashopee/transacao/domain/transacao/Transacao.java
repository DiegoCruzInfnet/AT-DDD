package br.com.streaming.spotfydashopee.transacao.domain.transacao;

import br.com.streaming.spotfydashopee.shared.domain.AggregateRoot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Transacao implements AggregateRoot {
    private Long id;
    private StatusTransacao statusTransacao;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private String comerciante;
    private Long contaId;

    public boolean isAltaFrequencia(List<Transacao> transacoesRecentes) {
        return transacoesRecentes.size() >= 3;
    }
    public boolean isDuplicada(List<Transacao> transacoesRecentes) {
        long quantidadeSemelhantes = transacoesRecentes.stream()
                .filter(t -> t.getValor().equals(this.valor)
                        && t.getComerciante().equals(this.comerciante))
                .count();
        return quantidadeSemelhantes >= 2;
    }
    public Transacao aprovar() {
        return new Transacao(this.id, StatusTransacao.APROVADA, this.valor, this.dataHora, this.comerciante, this.contaId);
    }

    public Transacao recusar() {
        return new Transacao(this.id, StatusTransacao.RECUSADA, this.valor, this.dataHora, this.comerciante, this.contaId);
    }
}

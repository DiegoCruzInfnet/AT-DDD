package br.com.streaming.spotfydashopee.transacao.infrastructure;

import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.StatusTransacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacoes")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TransacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private StatusTransacao statusTransacao;

    private BigDecimal valor;

    private LocalDateTime dataHora;

    private String comerciante;

    private Long contaId;

    public Transacao toDomain() {
        return new Transacao(id, statusTransacao, valor, dataHora, comerciante, contaId);
    }

    public static TransacaoEntity fromDomain(Transacao transacao) {
        return new TransacaoEntity(
                transacao.getId(),
                transacao.getStatusTransacao(),
                transacao.getValor(),
                transacao.getDataHora(),
                transacao.getComerciante(),
                transacao.getContaId()
        );
    }
}
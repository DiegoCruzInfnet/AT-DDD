package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Assinatura;
import br.com.streaming.spotfydashopee.streaming.domain.conta.StatusAssinatura;
import br.com.streaming.spotfydashopee.streaming.domain.conta.TipoDePlano;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Embeddable
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AssinaturaEmbedded {
    private long id;

    @Enumerated(EnumType.STRING)
    private TipoDePlano tipoDePlano;

    private LocalDate dataInicio;
    private LocalDate dataFim;

    @Enumerated(EnumType.STRING)
    private StatusAssinatura statusAssinatura;

    public Assinatura toDomain() {
        return new Assinatura(id, tipoDePlano, dataInicio, dataFim, statusAssinatura);
    }

    public static AssinaturaEmbedded fromDomain(Assinatura assinatura) {
        return new AssinaturaEmbedded(
                assinatura.getId(),
                assinatura.getTipoDePlano(),
                assinatura.getDataInicio(),
                assinatura.getDataFim(),
                assinatura.getStatusAssinatura()
        );
    }
}
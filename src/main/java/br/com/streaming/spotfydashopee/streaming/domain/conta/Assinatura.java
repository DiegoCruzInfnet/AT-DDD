package br.com.streaming.spotfydashopee.streaming.domain.conta;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Assinatura {
    private long id;
    private TipoDePlano tipoDePlano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusAssinatura statusAssinatura;
}

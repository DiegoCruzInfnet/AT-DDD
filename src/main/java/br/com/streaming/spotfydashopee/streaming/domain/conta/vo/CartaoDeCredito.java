package br.com.streaming.spotfydashopee.streaming.domain.conta.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CartaoDeCredito {
    private String nomeTitular;
    private String numero;
    private LocalDate validade;
    private String cvv;
    private Boolean ativo;

    public boolean isAtivo() {
        return this.ativo;
    }

    public boolean isValido() {
        return validade != null && validade.isAfter(LocalDate.now())
                && numero != null && !numero.isBlank()
                && cvv != null && cvv.length() == 3;
    }
}

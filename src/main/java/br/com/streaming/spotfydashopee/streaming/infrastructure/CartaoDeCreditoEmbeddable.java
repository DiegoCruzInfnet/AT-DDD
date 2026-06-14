package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.conta.vo.CartaoDeCredito;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Embeddable
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CartaoDeCreditoEmbeddable {
    private String nomeTitular;
    private String numero;
    private LocalDate validade;
    private String cvv;
    private Boolean ativo;

    public CartaoDeCredito toDomain() {
        return new CartaoDeCredito(nomeTitular, numero, validade, cvv, ativo);
    }

    public static CartaoDeCreditoEmbeddable fromDomain(CartaoDeCredito cartao) {
        return new CartaoDeCreditoEmbeddable(
                cartao.getNomeTitular(),
                cartao.getNumero(),
                cartao.getValidade(),
                cartao.getCvv(),
                cartao.isAtivo()
        );
    }
}
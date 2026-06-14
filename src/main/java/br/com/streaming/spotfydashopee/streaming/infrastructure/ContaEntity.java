package br.com.streaming.spotfydashopee.streaming.infrastructure;

import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.domain.conta.StatusConta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;

@Entity
@Table(name = "contas")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ContaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    private StatusConta status;

    @Embedded
    private CartaoDeCreditoEmbeddable cartao;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "id", column = @Column(name = "assinatura_id"))//PARA NÃO TER QUE FAZER UMA TABELA PARA ASSINATURA
    })
    private AssinaturaEmbedded assinatura;

    public Conta toDomain() {
        return new Conta(
                id,
                nome,
                email,
                senha,
                status,
                cartao.toDomain(),
                assinatura.toDomain()
        );
    }

    public static ContaEntity fromDomain(Conta conta) {
        return new ContaEntity(
                conta.getId(),
                conta.getNome(),
                conta.getEmail(),
                conta.getSenha(),
                conta.getStatus(),
                CartaoDeCreditoEmbeddable.fromDomain(conta.getCartao()),
                AssinaturaEmbedded.fromDomain(conta.getAssinatura())
        );
    }
}
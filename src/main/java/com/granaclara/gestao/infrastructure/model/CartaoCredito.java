package com.granaclara.gestao.infrastructure.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.granaclara.gestao.infrastructure.exceptions.AjusteLimiteCartaoException;
import com.granaclara.gestao.infrastructure.exceptions.LimiteInsuficienteException;
import com.granaclara.gestao.infrastructure.exceptions.PagamentoFaturaException;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "cartao_credito")
public class CartaoCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cartao_credito_id")
    private Long id;
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false)
    private BigDecimal limite;
    @Column(name = "limite_utilizado", nullable = false)
    private BigDecimal limiteUtilizado;
    @Column(name = "vencimento_fatura", nullable = false)
    @JsonFormat(pattern = "dd")
    private LocalDate vencimentoFatura;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conta_bancaria_id", nullable = false)
    private ContaBancaria contaBancaria;


    public void aumentarLimite(BigDecimal novoLimite) {
        if (novoLimite == null) {
            throw new AjusteLimiteCartaoException("Novo limite não pode ser nulo");
        }

        if (novoLimite.compareTo(limiteUtilizado) < 0) {
            throw new AjusteLimiteCartaoException("Não é possivel diminuir o limite que ja está comprometid");
        }

        if (novoLimite.compareTo(BigDecimal.ZERO) < 0) {
            throw new AjusteLimiteCartaoException("O limite não pode ser menor que 0");
        }

        this.limite = novoLimite;
    }

    public void comprar(BigDecimal valor) {
        if (this.limiteUtilizado.add(valor).compareTo(limite) < 0) throw new LimiteInsuficienteException();

        this.limiteUtilizado = limiteUtilizado.add(valor);
    }

    public void alterarNome(String novoNome) {
        this.nome = novoNome;
    }

    public void pagarFatura(BigDecimal valor) {
        if (valor.compareTo(limiteUtilizado) > 0) throw new PagamentoFaturaException("O valor não pode ser maior que o limite utilizado");
        if (valor == null) throw new PagamentoFaturaException("O valor não pode ser nulo");
        if (valor.compareTo(BigDecimal.ZERO) <= 0) throw new PagamentoFaturaException("O valor não pode ser negativo ou igual igual a 0");

        this.limiteUtilizado = limiteUtilizado.subtract(valor);
    }



}

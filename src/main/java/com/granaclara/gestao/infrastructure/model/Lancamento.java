package com.granaclara.gestao.infrastructure.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.granaclara.gestao.infrastructure.exceptions.JurosException;
import com.granaclara.gestao.infrastructure.exceptions.ValorException;
import com.granaclara.gestao.infrastructure.model.enums.FormaPagamento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "lancamento")
public class Lancamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lancamento_id")
    private Long id;
    @Column(name = "data_lancamento", nullable = false)
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataLancamento;
    @Column(nullable = false)
    private BigDecimal valor;
    @Column(name = "forma_pagamento", nullable = false)
    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;
    @Column(nullable = false)
    private Integer parcelas;
    @Column(nullable = false)
    private BigDecimal juros;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conta_bancaria_id", nullable = false)
    private ContaBancaria contaBancaria;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cartao_credito_id")
    private CartaoCredito cartaoCredito;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "favorecido_id", nullable = false)
    private Favorecido favorecido;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public void alterarValor(BigDecimal novoValor) {
        if (novoValor == null) throw new ValorException("Valor não pode ser null");
        if (novoValor.compareTo(BigDecimal.ZERO) <= 0) throw new ValorException("Valor não pode ser menor ou igual a 0");
        this.valor = novoValor;
    }

    public void defineValor(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) throw new ValorException("Valor não pode ser menor ou igual a 0");
        this.valor = valor;
    }

    public void alterarCategoria(Categoria novaCategoria) {
        this.categoria = novaCategoria;
    }

    public void alterarFavorecido(Favorecido novoFavorecido) {
        this.favorecido = novoFavorecido;
    }

    public void alterarConta(ContaBancaria novaContaBancaria) {
        this.contaBancaria = novaContaBancaria;
    }

    public List<BigDecimal> gerarParcelas(BigDecimal valorTotal, Integer quantidadeParcelas, BigDecimal jurosTotais) {
        if (jurosTotais.compareTo(BigDecimal.ZERO) < 0) throw new JurosException("O valor dos juros não pode ser menor que zero");
        List<BigDecimal> parcelas = new ArrayList<>();

        if (jurosTotais.compareTo(BigDecimal.ZERO) > 0) {
            valorTotal = valorTotal.multiply(jurosTotais);
        }
        BigDecimal quantidade = BigDecimal.valueOf(quantidadeParcelas);
        BigDecimal valorParcela = valorTotal.divide(quantidade, 2, RoundingMode.DOWN);
        BigDecimal resto = valorTotal.subtract(valorParcela.multiply(quantidade));

        for (int i = 0; i < quantidadeParcelas; i ++) {
            parcelas.add(valorParcela);
        }

        parcelas.set(quantidadeParcelas-1, parcelas.get(quantidadeParcelas-1).add(resto));

        return parcelas;
    }


}

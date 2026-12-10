package com.granaclara.gestao.infrastructure.model;

import com.granaclara.gestao.infrastructure.exceptions.SaldoInsuficienteException;
import com.granaclara.gestao.infrastructure.model.enums.TipoContaBancaria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "conta_bancaria")
public class ContaBancaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "conta_id")
    private Long id;
    @Column(length = 100, nullable = false)
    private String nome;
    @Column(nullable = false)
    private BigDecimal saldo;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoContaBancaria tipoContaBancaria;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public void definirSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public void alterarNome(String novoNome) {
        this.nome = novoNome;
    }

    public void alterarTipoConta(TipoContaBancaria novoTipo) {
        this.tipoContaBancaria = novoTipo;
    }

    public void pagar(BigDecimal valor) {
        //retorna -1 se o numero for menor que o outro, 0 se forem iguais e 1 se for maior
        if (this.saldo.compareTo(valor) < 0) throw new SaldoInsuficienteException();
        this.saldo = saldo.subtract(valor);
    }

    public void receber(BigDecimal valor) {
        this.saldo = saldo.add(valor);
    }
}

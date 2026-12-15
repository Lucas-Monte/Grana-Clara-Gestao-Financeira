package com.granaclara.gestao.infrastructure.model;

import com.granaclara.gestao.business.dto.Request.CategoriaRequest;
import com.granaclara.gestao.business.dto.Response.CategoriaResponse;
import com.granaclara.gestao.infrastructure.exceptions.CategoriaException;
import com.granaclara.gestao.infrastructure.model.enums.TipoCategoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "categoria")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoria_id")
    private Long id;
    @Column(nullable = false, length = 150)
    private String nome;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCategoria tipoCategoria;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public void alterarDados(Categoria alterado) {
        if (this.nome.equals(alterado.getNome()) && this.tipoCategoria.equals(alterado.getTipoCategoria())) throw new CategoriaException("Ja existe outra categoria igual");
        this.nome = alterado.getNome();
        this.tipoCategoria = alterado.getTipoCategoria();
    }
}

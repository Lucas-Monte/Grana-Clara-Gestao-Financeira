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
@Table(uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_categoria_nome_tipo_usuario",
                columnNames = {"nome", "tipo_categoria","usuario_id"}
        )
})
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categoria_id")
    private Long id;
    @Column(nullable = false, length = 150)
    private String nome;
    @Column(name = "tipo_categoria", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoCategoria tipoCategoria;
    @Column(name = "ativo", nullable = false)
    private Boolean ativo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public void alterarDados(String nome, TipoCategoria tipoCategoria) {
        if (this.nome.equals(nome) && this.tipoCategoria.equals(tipoCategoria)) throw new CategoriaException("A categoria permanece igual");
        this.nome = nome;
        this.tipoCategoria = tipoCategoria;
    }

    public void desativar() {
        if (this.ativo) {
            this.ativo = false;
        } else {
            throw new CategoriaException("Categoria ja está inativa");
        }

    }

    public void ativar() {
        if (!this.ativo) {
            this.ativo = true;
        }else {
            throw new CategoriaException("Categoria ja está ativa");
        }
    }
}

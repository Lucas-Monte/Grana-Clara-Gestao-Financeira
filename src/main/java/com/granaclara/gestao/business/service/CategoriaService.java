package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.CategoriaRequest;
import com.granaclara.gestao.business.dto.Response.CategoriaResponse;
import com.granaclara.gestao.infrastructure.model.Categoria;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponse criar(CategoriaRequest request, Usuario usuario) {
        //verificar se ja não existe a categoria criada
        //instaciar uma categoria com os dados do request
        //salvar no banco
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<CategoriaResponse> listar(Usuario usuario) {
        //criar metodo de listagem de tudo do usuario
        throw new UnsupportedOperationException("Não implementado");
    }

    public CategoriaResponse buscarPorId(Long id, Usuario usuario) {
        //criar metodo de busca por id e usuario
        throw new UnsupportedOperationException("Não implementado");
    }

    public CategoriaResponse alterar(Long id, CategoriaRequest request, Usuario usuario) {
        //procurar por id e usuario
        //fazer alterações
        //metodo do model

        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        //procurar por id e usuario
        throw new UnsupportedOperationException("Não implementado");
    }

    private Categoria buscarEntidade(Long id, Usuario usuario) {
        return categoriaRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }
}

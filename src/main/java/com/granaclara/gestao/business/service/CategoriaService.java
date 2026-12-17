package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.CategoriaRequest;
import com.granaclara.gestao.business.dto.Response.CategoriaResponse;
import com.granaclara.gestao.infrastructure.model.Categoria;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.CategoriaRepository;
import org.springframework.transaction.annotation.Transactional;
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

    @Transactional
    public CategoriaResponse criar(CategoriaRequest request, Usuario usuario) {
        if (categoriaRepository.existsByNomeAndTipoCategoriaAndUsuario(request.nome(), request.tipoCategoria(), usuario)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Categoria ja existe");

        Categoria novaCategoria = new Categoria();
        novaCategoria.setNome(request.nome());
        novaCategoria.setTipoCategoria(request.tipoCategoria());
        novaCategoria.setUsuario(usuario);
        novaCategoria.setAtivo(true);

        categoriaRepository.save(novaCategoria);
        return CategoriaResponse.from(novaCategoria);
    }
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar(Usuario usuario) {
        List<Categoria> categorias = categoriaRepository.findAllByUsuario(usuario);
        return categorias.stream()
                .map(CategoriaResponse::from)
                .toList();
    }
    @Transactional(readOnly = true)
    public CategoriaResponse buscarPorId(Long id, Usuario usuario) {
        Categoria procurada = buscarEntidade(id, usuario);
        return CategoriaResponse.from(procurada);
    }

    @Transactional
    public CategoriaResponse alterar(Long id, CategoriaRequest request, Usuario usuario) {
        Categoria procurada = buscarEntidade(id, usuario); // para rodar o 404 antes caso não ache

        if (categoriaRepository.existsByIdNotAndNomeAndTipoCategoriaAndUsuario(id, request.nome(), request.tipoCategoria(), usuario)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Categoria ja existe");
        }

        procurada.alterarDados(request.nome(), request.tipoCategoria());
        return CategoriaResponse.from(procurada);
    }

    @Transactional
    public void desativar(Long id, Usuario usuario) {
        Categoria procurada = buscarEntidade(id, usuario);
        procurada.desativar();
    }

    @Transactional
    public void ativar(Long id, Usuario usuario) {
        Categoria procurada = buscarEntidade(id, usuario);
        procurada.ativar();
    }

    private Categoria buscarEntidade(Long id, Usuario usuario) {
        return categoriaRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }
}

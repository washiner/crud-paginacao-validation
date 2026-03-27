package com.washiner.paginacao.service;

import com.washiner.paginacao.dto.CursoRequest;
import com.washiner.paginacao.dto.CursoResponse;
import com.washiner.paginacao.exception.EntidadeNaoEncontradaException;
import com.washiner.paginacao.model.CursoModel;
import com.washiner.paginacao.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    // @Transactional → se qualquer coisa falhar, desfaz tudo
    // garante que o banco nunca fica pela metade
    @Transactional
    public CursoResponse salvar(CursoRequest dto) {
        CursoModel curso = new CursoModel();
        curso.setNome(dto.nome());
        return CursoResponse.from(cursoRepository.save(curso));
    }

    // @Transactional(readOnly = true) → só leitura
    // mais performático — o banco sabe que não vai alterar nada
    @Transactional(readOnly = true)
    public Page<CursoResponse> listar(Pageable pageable) {
        return cursoRepository.findAll(pageable)
                .map(CursoResponse::from);
    }

    @Transactional(readOnly = true)
    public CursoResponse buscarPorId(Long id) {
        return cursoRepository.findById(id)
                .map(CursoResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Curso não encontrado"));
    }

    // método interno — usado por outros Services
    // não retorna DTO — retorna a entidade
    @Transactional(readOnly = true)
    public CursoModel buscarEntidadePorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Curso não encontrado"));
    }

    @Transactional
    public CursoResponse atualizar(Long id, CursoRequest dto) {
        CursoModel curso = buscarEntidadePorId(id);
        curso.setNome(dto.nome());
        return CursoResponse.from(cursoRepository.save(curso));
    }

    @Transactional
    public void deletar(Long id) {
        CursoModel curso = buscarEntidadePorId(id);
        cursoRepository.delete(curso);
    }
}
//```
//
//Percebeu os dois tipos de `@Transactional`?
//        ```
//@Transactional              → leitura e escrita → save, update, delete
//@Transactional(readOnly=true) → só leitura → findAll, findById

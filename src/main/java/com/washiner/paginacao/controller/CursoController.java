package com.washiner.paginacao.controller;

import com.washiner.paginacao.dto.CursoRequest;
import com.washiner.paginacao.dto.CursoResponse;
import com.washiner.paginacao.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @PostMapping
    public ResponseEntity<CursoResponse> salvar(
            @RequestBody @Valid CursoRequest dto) {
        return ResponseEntity.status(201).body(cursoService.salvar(dto));
    }

    // Pageable → recebe page, size e sort como parâmetros na URL
    // @PageableDefault → define valores padrão quando não informado
    // size = 10 → 10 registros por página
    // sort = "nome" → ordenado por nome
    @GetMapping
    public ResponseEntity<Page<CursoResponse>> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return ResponseEntity.ok(cursoService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid CursoRequest dto) {
        return ResponseEntity.ok(cursoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        cursoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
//```
//
//Percebeu o `Pageable` no `GET`?
//        ```
//Sem Pageable → GET /cursos → retorna TODOS de uma vez
//Com Pageable → GET /cursos?page=0&size=10&sort=nome → retorna 10 por página
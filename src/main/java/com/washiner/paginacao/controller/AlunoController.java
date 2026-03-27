package com.washiner.paginacao.controller;

import com.washiner.paginacao.dto.AlunoRequest;
import com.washiner.paginacao.dto.AlunoResponse;
import com.washiner.paginacao.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    public ResponseEntity<AlunoResponse> salvar(
            @RequestBody @Valid AlunoRequest dto) {
        return ResponseEntity.status(201).body(alunoService.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<Page<AlunoResponse>> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return ResponseEntity.ok(alunoService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponse> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(alunoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AlunoRequest dto) {
        return ResponseEntity.ok(alunoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
//```
//
//Agora roda a aplicação e testa no Swagger seguindo essa ordem:
//        ```
//        1. POST /cursos        → cria um curso
//2. POST /professores   → cria um professor
//3. POST /carteiras     → cria uma carteira
//4. POST /disciplinas   → cria uma disciplina com professorId
//5. POST /alunos        → cria um aluno com cursoId e disciplinaIds
//6. GET  /alunos        → lista com paginação!
package com.washiner.paginacao.controller;

import com.washiner.paginacao.dto.ProfessorRequest;
import com.washiner.paginacao.dto.ProfessorResponse;
import com.washiner.paginacao.service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/professores")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorResponse> salvar(
            @RequestBody @Valid ProfessorRequest dto) {
        return ResponseEntity.status(201).body(professorService.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<Page<ProfessorResponse>> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return ResponseEntity.ok(professorService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponse> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(professorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid ProfessorRequest dto) {
        return ResponseEntity.ok(professorService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        professorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
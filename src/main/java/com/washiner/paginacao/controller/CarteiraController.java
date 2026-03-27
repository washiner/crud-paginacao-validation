package com.washiner.paginacao.controller;

import com.washiner.paginacao.dto.CarteiraRequest;
import com.washiner.paginacao.dto.CarteiraResponse;
import com.washiner.paginacao.service.CarteiraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carteiras")
@RequiredArgsConstructor
public class CarteiraController {

    private final CarteiraService carteiraService;

    @PostMapping
    public ResponseEntity<CarteiraResponse> salvar(
            @RequestBody @Valid CarteiraRequest dto) {
        return ResponseEntity.status(201).body(carteiraService.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<Page<CarteiraResponse>> listar(
            @PageableDefault(size = 10, sort = "numero") Pageable pageable) {
        return ResponseEntity.ok(carteiraService.listar(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarteiraResponse> buscarPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(carteiraService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarteiraResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid CarteiraRequest dto) {
        return ResponseEntity.ok(carteiraService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        carteiraService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

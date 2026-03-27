package com.washiner.paginacao.service;

import com.washiner.paginacao.dto.ProfessorRequest;
import com.washiner.paginacao.dto.ProfessorResponse;
import com.washiner.paginacao.exception.EntidadeNaoEncontradaException;
import com.washiner.paginacao.model.ProfessorModel;
import com.washiner.paginacao.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    @Transactional
    public ProfessorResponse salvar(ProfessorRequest dto) {
        ProfessorModel professor = new ProfessorModel();
        professor.setNome(dto.nome());
        professor.setEmail(dto.email());
        return ProfessorResponse.from(professorRepository.save(professor));
    }

    @Transactional(readOnly = true)
    public Page<ProfessorResponse> listar(Pageable pageable) {
        return professorRepository.findAll(pageable)
                .map(ProfessorResponse::from);
    }

    @Transactional(readOnly = true)
    public ProfessorResponse buscarPorId(Long id) {
        return professorRepository.findById(id)
                .map(ProfessorResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Professor não encontrado"));
    }

    @Transactional(readOnly = true)
    public ProfessorModel buscarEntidadePorId(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Professor não encontrado"));
    }

    @Transactional
    public ProfessorResponse atualizar(Long id, ProfessorRequest dto) {
        ProfessorModel professor = buscarEntidadePorId(id);
        professor.setNome(dto.nome());
        professor.setEmail(dto.email());
        return ProfessorResponse.from(professorRepository.save(professor));
    }

    @Transactional
    public void deletar(Long id) {
        ProfessorModel professor = buscarEntidadePorId(id);
        professorRepository.delete(professor);
    }
}

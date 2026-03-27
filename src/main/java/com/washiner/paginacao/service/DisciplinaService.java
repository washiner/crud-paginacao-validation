package com.washiner.paginacao.service;

import com.washiner.paginacao.dto.DisciplinaRequest;
import com.washiner.paginacao.dto.DisciplinaResponse;
import com.washiner.paginacao.exception.EntidadeNaoEncontradaException;
import com.washiner.paginacao.model.DisciplinaModel;
import com.washiner.paginacao.model.ProfessorModel;
import com.washiner.paginacao.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final ProfessorService professorService;

    @Transactional
    public DisciplinaResponse salvar(DisciplinaRequest dto) {
        // busca o professor pelo id que veio no Request
        ProfessorModel professor = professorService
                .buscarEntidadePorId(dto.professorId());

        DisciplinaModel disciplina = new DisciplinaModel();
        disciplina.setNome(dto.nome());
        disciplina.setProfessor(professor); // ← associa o professor
        return DisciplinaResponse.from(disciplinaRepository.save(disciplina));
    }

    @Transactional(readOnly = true)
    public Page<DisciplinaResponse> listar(Pageable pageable) {
        return disciplinaRepository.findAll(pageable)
                .map(DisciplinaResponse::from);
    }

    @Transactional(readOnly = true)
    public DisciplinaResponse buscarPorId(Long id) {
        return disciplinaRepository.findById(id)
                .map(DisciplinaResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Disciplina não encontrada"));
    }

    @Transactional(readOnly = true)
    public DisciplinaModel buscarEntidadePorId(Long id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Disciplina não encontrada"));
    }

    @Transactional
    public DisciplinaResponse atualizar(Long id, DisciplinaRequest dto) {
        DisciplinaModel disciplina = buscarEntidadePorId(id);
        ProfessorModel professor = professorService
                .buscarEntidadePorId(dto.professorId());
        disciplina.setNome(dto.nome());
        disciplina.setProfessor(professor);
        return DisciplinaResponse.from(disciplinaRepository.save(disciplina));
    }

    @Transactional
    public void deletar(Long id) {
        DisciplinaModel disciplina = buscarEntidadePorId(id);
        disciplinaRepository.delete(disciplina);
    }
}

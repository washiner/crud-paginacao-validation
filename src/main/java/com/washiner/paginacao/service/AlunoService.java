package com.washiner.paginacao.service;

import com.washiner.paginacao.dto.AlunoRequest;
import com.washiner.paginacao.dto.AlunoResponse;
import com.washiner.paginacao.exception.EntidadeNaoEncontradaException;
import com.washiner.paginacao.model.AlunoModel;
import com.washiner.paginacao.model.CarteiraModel;
import com.washiner.paginacao.model.CursoModel;
import com.washiner.paginacao.model.DisciplinaModel;
import com.washiner.paginacao.repository.AlunoRepository;
import com.washiner.paginacao.repository.CarteiraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final CarteiraRepository carteiraRepository;
    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;

    @Transactional
    public AlunoResponse salvar(AlunoRequest dto) {
        // busca o curso pelo id
        CursoModel curso = cursoService.buscarEntidadePorId(dto.cursoId());

        // busca a carteira se tiver id
        CarteiraModel carteira = null;
        if (dto.carteiraId() != null) {
            carteira = carteiraRepository.findById(dto.carteiraId())
                    .orElseThrow(() -> new EntidadeNaoEncontradaException(
                            "Carteira não encontrada"));
        }

        // busca as disciplinas se tiver ids
        List<DisciplinaModel> disciplinas = List.of();
        if (dto.disciplinaIds() != null && !dto.disciplinaIds().isEmpty()) {
            disciplinas = dto.disciplinaIds()
                    .stream()
                    .map(disciplinaService::buscarEntidadePorId)
                    .toList();
        }

        AlunoModel aluno = new AlunoModel();
        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setCurso(curso);           // ← associa o curso
        aluno.setCarteira(carteira);     // ← associa a carteira
        aluno.setDisciplinas(disciplinas); // ← associa as disciplinas

        return AlunoResponse.from(alunoRepository.save(aluno));
    }

    @Transactional(readOnly = true)
    public Page<AlunoResponse> listar(Pageable pageable) {
        return alunoRepository.findAll(pageable)
                .map(AlunoResponse::from);
    }

    @Transactional(readOnly = true)
    public AlunoResponse buscarPorId(Long id) {
        return alunoRepository.findById(id)
                .map(AlunoResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Aluno não encontrado"));
    }

    @Transactional(readOnly = true)
    public AlunoModel buscarEntidadePorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Aluno não encontrado"));
    }

    @Transactional
    public AlunoResponse atualizar(Long id, AlunoRequest dto) {
        AlunoModel aluno = buscarEntidadePorId(id);
        CursoModel curso = cursoService.buscarEntidadePorId(dto.cursoId());

        List<DisciplinaModel> disciplinas = List.of();
        if (dto.disciplinaIds() != null && !dto.disciplinaIds().isEmpty()) {
            disciplinas = dto.disciplinaIds()
                    .stream()
                    .map(disciplinaService::buscarEntidadePorId)
                    .toList();
        }

        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setCurso(curso);
        aluno.setDisciplinas(disciplinas);

        return AlunoResponse.from(alunoRepository.save(aluno));
    }

    @Transactional
    public void deletar(Long id) {
        AlunoModel aluno = buscarEntidadePorId(id);
        alunoRepository.delete(aluno);
    }
}

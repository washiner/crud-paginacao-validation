package com.washiner.paginacao.service;

import com.washiner.paginacao.dto.CarteiraRequest;
import com.washiner.paginacao.dto.CarteiraResponse;
import com.washiner.paginacao.exception.EntidadeNaoEncontradaException;
import com.washiner.paginacao.model.CarteiraModel;
import com.washiner.paginacao.repository.CarteiraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CarteiraService {

    private final CarteiraRepository carteiraRepository;

    @Transactional
    public CarteiraResponse salvar(CarteiraRequest dto) {
        CarteiraModel carteira = new CarteiraModel();
        carteira.setNumero(dto.numero());
        return CarteiraResponse.from(carteiraRepository.save(carteira));
    }

    @Transactional(readOnly = true)
    public Page<CarteiraResponse> listar(Pageable pageable) {
        return carteiraRepository.findAll(pageable)
                .map(CarteiraResponse::from);
    }

    @Transactional(readOnly = true)
    public CarteiraResponse buscarPorId(Long id) {
        return carteiraRepository.findById(id)
                .map(CarteiraResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Carteira não encontrada"));
    }

    @Transactional(readOnly = true)
    public CarteiraModel buscarEntidadePorId(Long id) {
        return carteiraRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(
                        "Carteira não encontrada"));
    }

    @Transactional
    public CarteiraResponse atualizar(Long id, CarteiraRequest dto) {
        CarteiraModel carteira = buscarEntidadePorId(id);
        carteira.setNumero(dto.numero());
        return CarteiraResponse.from(carteiraRepository.save(carteira));
    }

    @Transactional
    public void deletar(Long id) {
        CarteiraModel carteira = buscarEntidadePorId(id);
        carteiraRepository.delete(carteira);
    }
}
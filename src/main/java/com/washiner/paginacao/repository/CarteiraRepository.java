package com.washiner.paginacao.repository;

import com.washiner.paginacao.model.CarteiraModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarteiraRepository extends JpaRepository<CarteiraModel, Long> {
}

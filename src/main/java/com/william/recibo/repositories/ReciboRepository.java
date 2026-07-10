package com.william.recibo.repositories;

import com.william.recibo.domain.entities.Recibo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReciboRepository extends JpaRepository<Recibo, Long> {
    boolean existsByNumeroReciboAndPagadorId(Integer numeroRecibo, Long pagadorId);
}

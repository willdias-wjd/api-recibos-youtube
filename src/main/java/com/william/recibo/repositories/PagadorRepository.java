package com.william.recibo.repositories;

import com.william.recibo.domain.entities.Pagador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PagadorRepository extends JpaRepository<Pagador, Long> {
    Optional<Pagador> findByCpf(String cpf);
}

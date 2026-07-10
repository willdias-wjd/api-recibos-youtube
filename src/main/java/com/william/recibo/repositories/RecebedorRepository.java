package com.william.recibo.repositories;

import com.william.recibo.domain.entities.Recebedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecebedorRepository extends JpaRepository<Recebedor, Long> {
    Optional<Recebedor> findByCpf(String cpf);
}

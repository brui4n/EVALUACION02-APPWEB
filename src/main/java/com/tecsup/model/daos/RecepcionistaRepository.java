package com.tecsup.model.daos;

import com.tecsup.model.entities.Recepcionista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecepcionistaRepository extends JpaRepository<Recepcionista, Integer> {
    Recepcionista findByEmail(String email);
}
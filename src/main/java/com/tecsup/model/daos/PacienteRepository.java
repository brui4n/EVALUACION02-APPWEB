package com.tecsup.model.daos;

import com.tecsup.model.entities.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {

    @Query("SELECT p FROM Paciente p WHERE LOWER(p.nombres) LIKE LOWER(CONCAT('%', :query, '%')) " +
            "OR LOWER(p.dni) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Paciente> buscarPorNombreODni(@Param("query") String query);
}

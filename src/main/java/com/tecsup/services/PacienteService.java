package com.tecsup.services;

import com.tecsup.model.entities.Paciente;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PacienteService {
    Paciente registrar(Paciente paciente);
    Paciente actualizar(Paciente paciente);
    List<Paciente> listar();
    Paciente obtenerPorId(Integer id);
    void desactivar(Integer id);
}

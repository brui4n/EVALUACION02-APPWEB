package com.tecsup.services;

import com.tecsup.model.daos.HistoriaClinicaRepository;
import com.tecsup.model.daos.PacienteRepository;
import com.tecsup.model.entities.Paciente;
import com.tecsup.model.entities.HistoriaClinica;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepo;


    @Override
    public Paciente registrar(Paciente paciente) {
        if (paciente.getIdPaciente() != null) {

            return pacienteRepo.save(paciente);
        }


        HistoriaClinica hc = new HistoriaClinica();
        hc.setPaciente(paciente);
        hc.setAntecedentes(new ArrayList<>());

        paciente.setHistoriaClinica(hc);


        return pacienteRepo.save(paciente);
    }

    @Override
    public Paciente actualizar(Paciente paciente) {
        return pacienteRepo.save(paciente);
    }

    @Override
    public List<Paciente> listar() {
        return pacienteRepo.findAll();
    }

    @Override
    public Paciente obtenerPorId(Integer id) {
        return pacienteRepo.findById(id).orElse(null);
    }

    @Override
    public void desactivar(Integer id) {
        Paciente paciente = obtenerPorId(id);
        if (paciente != null) {
            paciente.setEstado(Paciente.Estado.INACTIVO);
            pacienteRepo.save(paciente);
        }
    }
}
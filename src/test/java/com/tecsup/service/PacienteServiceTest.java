package com.tecsup.service;

import com.tecsup.model.entities.Paciente;
import com.tecsup.model.entities.HistoriaClinica;
import com.tecsup.model.daos.PacienteRepository;
import com.tecsup.model.daos.HistoriaClinicaRepository;

import com.tecsup.services.PacienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PacienteServiceTest {

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private HistoriaClinicaRepository historiaClinicaRepo;

    @Test
    @Transactional
    void testRegistrarPaciente_creaHistoriaClinica() {
        // 1️⃣ Crear un paciente nuevo
        Paciente p = new Paciente();
        p.setDni("12345678");
        p.setNombres("Juan");
        p.setApellidos("Pérez");
        p.setDireccion("Lima");
        p.setCorreo("juan@correo.com");
        p.setTelefono("999999999");

        // 2️⃣ Registrar con el servicio
        Paciente registrado = pacienteService.registrar(p);

        // 3️⃣ Verificar que se guardó el paciente
        assertThat(registrado.getIdPaciente()).isNotNull();

        // 4️⃣ Verificar que tenga historia clínica asociada
        HistoriaClinica hc = historiaClinicaRepo.findAll().stream()
                .filter(h -> h.getPaciente().getIdPaciente().equals(registrado.getIdPaciente()))
                .findFirst()
                .orElse(null);

        System.out.println("Paciente guardado con ID: " + registrado.getIdPaciente());
        System.out.println("Historia clínica encontrada: " + (hc != null ? hc.getIdHistoria() : "NO EXISTE"));

        assertThat(hc).isNotNull();
    }
}
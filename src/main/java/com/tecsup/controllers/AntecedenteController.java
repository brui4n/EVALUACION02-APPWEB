package com.tecsup.controllers;

import com.tecsup.model.entities.*;
import com.tecsup.model.daos.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/antecedentes")
public class AntecedenteController {

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private AntecedenteMedicoRepository antecedenteRepo;

    @GetMapping("/nuevo/{idPaciente}")
    public String nuevoAntecedente(@PathVariable Integer idPaciente, Model model) {
        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));

        AntecedenteMedico antecedente = new AntecedenteMedico();
        antecedente.setHistoriaClinica(paciente.getHistoriaClinica());

        model.addAttribute("antecedente", antecedente);
        model.addAttribute("paciente", paciente);
        return "formAntecedente";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute AntecedenteMedico antecedente) {
        antecedenteRepo.save(antecedente);
        return "redirect:/pacientes";
    }

    @GetMapping("/ver/{idPaciente}")
    public String verAntecedentes(@PathVariable Integer idPaciente, Model model) {
        Paciente paciente = pacienteRepo.findById(idPaciente)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
        model.addAttribute("paciente", paciente);
        model.addAttribute("antecedentes", paciente.getHistoriaClinica().getAntecedentes());
        return "listarAntecedentes";
    }
}
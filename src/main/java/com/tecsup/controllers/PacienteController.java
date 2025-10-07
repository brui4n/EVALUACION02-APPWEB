package com.tecsup.controllers;

import com.tecsup.model.daos.PacienteRepository;
import com.tecsup.model.entities.Paciente;
import com.tecsup.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private PacienteService pacienteService;


    @GetMapping
    public String listarPacientes(Model model) {

        List<Paciente> pacientes = pacienteService.listar();
        model.addAttribute("pacientes", pacientes);
        return "listarPacientes";
    }


    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {

        model.addAttribute("paciente", new Paciente());
        return "formPaciente";
    }


    @GetMapping("/editar/{id}")
    public String editarPaciente(@PathVariable("id") Integer id, Model model) {
        Paciente paciente = pacienteService.obtenerPorId(id);
        model.addAttribute("paciente", paciente);
        return "formPaciente";
    }


    @PostMapping("/guardar")
    public String guardarPaciente(@ModelAttribute("paciente") Paciente paciente) {
        pacienteService.registrar(paciente);
        return "redirect:/pacientes";
    }


    @GetMapping("/desactivar/{id}")
    public String desactivarPaciente(@PathVariable("id") Integer id) {
        pacienteService.desactivar(id);
        return "redirect:/pacientes";
    }

    @GetMapping("/cambiarEstado/{id}")
    public String cambiarEstado(@PathVariable("id") Integer id) {
        Paciente pac = pacienteService.obtenerPorId(id);
        if (pac != null) {
            if (pac.getEstado() == Paciente.Estado.ACTIVO) {
                pac.setEstado(Paciente.Estado.INACTIVO);
            } else {
                pac.setEstado(Paciente.Estado.ACTIVO);
            }
            pacienteService.registrar(pac);
        }
        return "redirect:/pacientes";
    }


    @GetMapping("/buscar")
    public String buscar(@RequestParam("query") String query, Model model) {
        List<Paciente> resultados;

        if (query == null || query.trim().isEmpty()) {
            resultados = pacienteRepo.findAll();
        } else {
            resultados = pacienteRepo.buscarPorNombreODni(query.trim());
        }

        model.addAttribute("pacientes", resultados);
        model.addAttribute("query", query);
        return "listarPacientes";
    }
}
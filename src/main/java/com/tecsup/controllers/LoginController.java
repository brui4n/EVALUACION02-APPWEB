package com.tecsup.controllers;

import com.tecsup.model.daos.RecepcionistaRepository;
import com.tecsup.model.entities.Recepcionista;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private RecepcionistaRepository recepcionistaRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @GetMapping("/")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Recepcionista recep = recepcionistaRepository.findByEmail(email);

        if (recep != null && passwordEncoder.matches(password, recep.getPassword())) {

            session.setAttribute("recepcionista", recep);
            return "redirect:/pacientes";
        } else {

            model.addAttribute("error", "Credenciales incorrectas");
            return "login";
        }
    }

    @GetMapping("/register")
    public String mostrarRegistro() {
        return "register";
    }

    @PostMapping("/register")
    public String registrar(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        String hashedPassword = passwordEncoder.encode(password);

        Recepcionista nuevo = new Recepcionista();
        nuevo.setNombre(nombre);
        nuevo.setEmail(email);
        nuevo.setPassword(hashedPassword);

        recepcionistaRepository.save(nuevo);

        model.addAttribute("mensaje", "Registro exitoso. Ahora puedes iniciar sesión.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
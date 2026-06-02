package com.paez.paezpost1u8.controller;

import com.paez.paezpost1u8.model.Estudiante;
import com.paez.paezpost1u8.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    // Listar estudiantes
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("estudiantes", service.obtenerTodos());
        return "estudiantes/lista";
    }

    // Mostrar formulario para nuevo estudiante
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        return "estudiantes/formulario";
    }

    // Guardar estudiante
    @PostMapping
    public String guardar(@Valid @ModelAttribute("estudiante") Estudiante estudiante,
                          BindingResult result) {
        if (result.hasErrors()) {
            return "estudiantes/formulario";
        }
        service.guardar(estudiante);
        return "redirect:/estudiantes";
    }

    // Editar estudiante
    @GetMapping("/editar/{id}")
    public String mostrarEdicion(@PathVariable Long id, Model model) {
        Estudiante estudiante = service.obtenerPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("estudiante", estudiante);
        return "estudiantes/formulario";
    }

    // Eliminar estudiante
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/estudiantes";
    }
}
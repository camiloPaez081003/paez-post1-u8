package com.paez.paezpost1u8.service;

import com.paez.paezpost1u8.model.Estudiante;
import com.paez.paezpost1u8.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;

    // Listar todos los estudiantes
    public List<Estudiante> obtenerTodos() {
        return repository.findAll();
    }

    // Obtener estudiante por ID
    public Optional<Estudiante> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // Guardar o actualizar estudiante
    public Estudiante guardar(Estudiante estudiante) {
        return repository.save(estudiante);
    }

    // Eliminar estudiante por ID
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
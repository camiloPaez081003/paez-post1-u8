package com.paez.paezpost1u8.repository;

import com.paez.paezpost1u8.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    // JpaRepository ya proporciona métodos CRUD: findAll, findById, save, delete, etc.
}
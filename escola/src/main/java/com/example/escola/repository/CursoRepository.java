package com.example.escola.repository; // Correção aqui

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.escola.model.Curso; // Correção no import

public interface CursoRepository extends JpaRepository<Curso, Long> {}
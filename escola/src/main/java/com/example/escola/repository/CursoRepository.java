package com.example.escola.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.escola.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {}
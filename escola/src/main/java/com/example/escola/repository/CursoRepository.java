package com.exemplo.escola.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.escola.model.Curso;
public interface CursoRepository extends JpaRepository<Curso, Long> {}
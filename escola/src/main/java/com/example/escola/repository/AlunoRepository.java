package com.exemplo.escola.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.escola.model.Aluno;
public interface AlunoRepository extends JpaRepository<Aluno, Long> {}
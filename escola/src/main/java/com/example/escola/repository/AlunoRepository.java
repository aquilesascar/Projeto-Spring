package com.example.escola.repository; // Correção aqui

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.escola.model.Aluno; // Correção no import

public interface AlunoRepository extends JpaRepository<Aluno, Long> {}  
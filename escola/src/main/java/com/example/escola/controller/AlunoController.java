package com.example.escola.controller;

import com.example.escola.model.Aluno;
import com.example.escola.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alunos")
@CrossOrigin(origins = "*")
public class AlunoController {

    @Autowired private AlunoRepository repository;

    @GetMapping
    public List<Aluno> listar() { return repository.findAll(); }

    @PostMapping
    public Aluno salvar(@RequestBody Aluno aluno) { return repository.save(aluno); }

    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {
        aluno.setId(id);
        return repository.save(aluno);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { repository.deleteById(id); }
}
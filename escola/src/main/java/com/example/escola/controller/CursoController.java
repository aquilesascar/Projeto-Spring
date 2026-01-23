package com.exemplo.escola.controller;

import com.exemplo.escola.model.Curso;
import com.exemplo.escola.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

    @Autowired private CursoRepository repository;

    @GetMapping
    public List<Curso> listar() { return repository.findAll(); }

    @PostMapping
    public Curso salvar(@RequestBody Curso curso) { return repository.save(curso); }

    @PutMapping("/{id}")
    public Curso atualizar(@PathVariable Long id, @RequestBody Curso curso) {
        curso.setId(id);
        return repository.save(curso);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { repository.deleteById(id); }
}   
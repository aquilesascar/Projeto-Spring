package com.example.escola.controller; // Correção aqui

import com.example.escola.model.Curso; // Correção no import
import com.example.escola.repository.CursoRepository; // Correção no import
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
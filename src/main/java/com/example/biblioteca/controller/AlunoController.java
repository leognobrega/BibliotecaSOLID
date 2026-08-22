package com.example.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.biblioteca.model.Aluno;
import com.example.biblioteca.service.AlunoService;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping
    public List<Aluno> listar() {
        return alunoService.listarTodos();
    }

    @GetMapping("/{codAluno}")
    public Aluno buscarPorCod(@PathVariable Long codAluno) {
        return alunoService.buscarPorCod(codAluno);
    }

    @PostMapping
    public Aluno cadastrar(@RequestBody Aluno aluno) {
        return alunoService.cadastrar(aluno);
    }

    @DeleteMapping("/{codAluno}")
    public void excluir(@PathVariable Long codAluno) {
        alunoService.excluir(codAluno);
    }
}
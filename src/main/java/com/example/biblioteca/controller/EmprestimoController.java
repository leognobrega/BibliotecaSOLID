package com.example.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.biblioteca.model.Emprestimo;
import com.example.biblioteca.service.EmprestimoService;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoService emprestimoService;

    @GetMapping
    public List<Emprestimo> listar() {
        return emprestimoService.listarTodos();
    }

    @GetMapping("/{codEmprestimo}")
    public Emprestimo buscarPorCod(@PathVariable Long codEmprestimo) {
        return emprestimoService.buscarPorCod(codEmprestimo);
    }

    @PostMapping
    public Emprestimo cadastrar(@RequestBody Emprestimo emprestimo) {
        return emprestimoService.cadastrar(emprestimo);
    }

    @PutMapping("/{codEmprestimo}/devolver")
    public void devolver(@PathVariable Long codEmprestimo) {
        emprestimoService.devolver(codEmprestimo);
    }
}
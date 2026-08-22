package com.example.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.biblioteca.model.Livro;
import com.example.biblioteca.service.LivroService;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public List<Livro> listar() {
        return livroService.listarTodos();
    }

    @GetMapping("/{codLivro}")
    public Livro buscarPorCod(@PathVariable Long codLivro) {
        return livroService.buscarPorCod(codLivro);
    }

    @PostMapping
    public Livro cadastrar(@RequestBody Livro livro) {
        return livroService.cadastrar(livro);
    }

    @DeleteMapping("/{codLivro}")
    public void excluir(@PathVariable Long codLivro) {
        livroService.excluir(codLivro);
    }
}



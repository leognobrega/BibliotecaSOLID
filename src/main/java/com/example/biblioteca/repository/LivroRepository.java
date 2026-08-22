package com.example.biblioteca.repository;

import java.util.List;

import com.example.biblioteca.model.Livro;

public interface LivroRepository {

    Livro salvar(Livro livro);

    List<Livro> listarTodos();

    Livro buscarPorCod(Long codLivro);

    void excluir(Long codLivro);
}
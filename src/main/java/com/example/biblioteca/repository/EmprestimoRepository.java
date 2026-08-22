package com.example.biblioteca.repository;

import java.util.List;

import com.example.biblioteca.model.Emprestimo;

public interface EmprestimoRepository {

    Emprestimo salvar(Emprestimo emprestimo);

    List<Emprestimo> listarTodos();

    Emprestimo buscarPorCod(Long codEmprestimo);

    void excluir(Long codEmprestimo);
}
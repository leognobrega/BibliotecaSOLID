package com.example.biblioteca.repository;

import java.util.List;

import com.example.biblioteca.model.Aluno;

public interface AlunoRepository {

    Aluno salvar(Aluno aluno);

    List<Aluno> listarTodos();

    Aluno buscarPorCod(Long codAluno);

    void excluir(Long codAluno);
}

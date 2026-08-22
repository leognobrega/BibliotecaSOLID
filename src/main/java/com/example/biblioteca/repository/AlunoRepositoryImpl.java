package com.example.biblioteca.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.biblioteca.model.Aluno;

@Repository
public class AlunoRepositoryImpl implements AlunoRepository {

    private List<Aluno> alunos = new ArrayList<>();

    private Long proximoCod = 1L;

    @Override
    public Aluno salvar(Aluno aluno) {

        aluno.setCodAluno(proximoCod);
        proximoCod++;

        alunos.add(aluno);

        return aluno;
    }

    @Override
    public List<Aluno> listarTodos() {
        return alunos;
    }

    @Override
    public Aluno buscarPorCod(Long codAluno) {

        for (Aluno aluno : alunos) {

            if (aluno.getCodAluno().equals(codAluno)) {
                return aluno;
            }
        }

        return null;
    }

    @Override
    public void excluir(Long codAluno) {

        Aluno aluno = buscarPorCod(codAluno);

        alunos.remove(aluno);
    }
}
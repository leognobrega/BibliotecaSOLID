package com.example.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Aluno;
import com.example.biblioteca.repository.AlunoRepository;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<Aluno> listarTodos() {
        return alunoRepository.listarTodos();
    }

    public Aluno buscarPorCod(Long codAluno) {

        Aluno aluno = alunoRepository.buscarPorCod(codAluno);

        if (aluno == null) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        return aluno;
    }

    public Aluno cadastrar(Aluno aluno) {
        return alunoRepository.salvar(aluno);
    }

    public void excluir(Long codAluno) {

        buscarPorCod(codAluno);

        alunoRepository.excluir(codAluno);
    }
}
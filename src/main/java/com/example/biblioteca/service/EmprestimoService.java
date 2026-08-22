package com.example.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Emprestimo;
import com.example.biblioteca.model.Livro;
import com.example.biblioteca.repository.EmprestimoRepository;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroService livroService;

    @Autowired
    private AlunoService alunoService;

    public List<Emprestimo> listarTodos() {
        return emprestimoRepository.listarTodos();
    }

    public Emprestimo buscarPorCod(Long codEmprestimo) {

        Emprestimo emprestimo = emprestimoRepository.buscarPorCod(codEmprestimo);

        if (emprestimo == null) {
            throw new RuntimeException("Empréstimo não encontrado.");
        }

        return emprestimo;
    }

    public Emprestimo cadastrar(Emprestimo emprestimo) {

        // Verifica se o aluno existe
        alunoService.buscarPorCod(emprestimo.getCodIdAluno());

        // Verifica se o livro existe
        Livro livro = livroService.buscarPorCod(emprestimo.getCodIdLivro());

        // Verifica se o livro está disponível
        if (!livro.getDisponivel()) {
            throw new RuntimeException("Livro não está disponível.");
        }

        // Livro passa a estar emprestado
        livro.setDisponivel(false);

        // Empréstimo fica ativo
        emprestimo.setAtivo(true);

        return emprestimoRepository.salvar(emprestimo);
    }

    public void devolver(Long codEmprestimo) {

        Emprestimo emprestimo = buscarPorCod(codEmprestimo);

        Livro livro = livroService.buscarPorCod(emprestimo.getCodIdLivro());

        livro.setDisponivel(true);

        emprestimo.setAtivo(false);
    }
}
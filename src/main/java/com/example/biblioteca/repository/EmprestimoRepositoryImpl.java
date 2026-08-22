package com.example.biblioteca.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.biblioteca.model.Emprestimo;

@Repository
public class EmprestimoRepositoryImpl implements EmprestimoRepository {

    private List<Emprestimo> emprestimos = new ArrayList<>();

    private Long proximoCod = 1L;

    @Override
    public Emprestimo salvar(Emprestimo emprestimo) {

        emprestimo.setCodEmprestimo(proximoCod);
        proximoCod++;

        emprestimos.add(emprestimo);

        return emprestimo;
    }

    @Override
    public List<Emprestimo> listarTodos() {
        return emprestimos;
    }

    @Override
    public Emprestimo buscarPorCod(Long codEmprestimo) {

        for (Emprestimo emprestimo : emprestimos) {

            if (emprestimo.getCodEmprestimo().equals(codEmprestimo)) {
                return emprestimo;
            }
        }

        return null;
    }

    @Override
    public void excluir(Long codEmprestimo) {

        Emprestimo emprestimo = buscarPorCod(codEmprestimo);

        emprestimos.remove(emprestimo);
    }
}
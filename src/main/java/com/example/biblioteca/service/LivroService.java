package com.example.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Livro;
import com.example.biblioteca.repository.LivroRepository;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public List<Livro> listarTodos() {
        return livroRepository.listarTodos();
    }

    public Livro buscarPorCod(Long codLivro) {

        Livro livro = livroRepository.buscarPorCod(codLivro);

        if (livro == null) {
            throw new RuntimeException("Livro não encontrado.");
        }

        return livro;
    }

    public Livro cadastrar(Livro livro) {
        marcarComoDisponivel(livro);
        return livroRepository.salvar(livro);
    }

    private void marcarComoDisponivel(Livro livro) {
        livro.setDisponivel(true);
    }

    public void excluir(Long codLivro) {
        buscarPorCod(codLivro);
        livroRepository.excluir(codLivro);
    }
}
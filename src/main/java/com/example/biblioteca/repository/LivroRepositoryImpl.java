package com.example.biblioteca.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.example.biblioteca.model.Livro;

@Repository
public class LivroRepositoryImpl implements LivroRepository {
    
    private List<Livro> livros = new ArrayList<>();
    private long proximoCod = 1L;

    @Override
    public Livro salvar(Livro livro) {
        livro.setCodLivro(proximoCod);
        proximoCod++;
        livros.add(livro);
        return livro;
    }

    @Override
    public List<Livro> listarTodos() {
        return livros;
    }

    @Override
public Livro buscarPorCod(Long codLivro) {

    for (Livro livro : livros) {

        if (livro.getCodLivro().equals(codLivro)) {
            return livro;
        }
    }

    return null;
}

    @Override
    public void excluir(Long codLivro) {
        Livro livro = buscarPorCod(codLivro);
        livros.remove(livro);
    }
}
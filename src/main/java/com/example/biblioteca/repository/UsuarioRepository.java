package com.example.biblioteca.repository;

import java.util.List;

import com.example.biblioteca.model.Usuario;

public interface UsuarioRepository {

    Usuario salvar(Usuario usuario);

    List<Usuario> listarTodos();

    Usuario buscarPorCod(Long codUsuario);

    void excluir(Long codUsuario);
}
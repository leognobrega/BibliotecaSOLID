package com.example.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.model.Usuario;
import com.example.biblioteca.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    public Usuario buscarPorCod(Long codUsuario) {

        Usuario usuario = usuarioRepository.buscarPorCod(codUsuario);

        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado.");
        }

        return usuario;
    }

    public Usuario cadastrar(Usuario usuario) {
        return usuarioRepository.salvar(usuario);
    }

    public void excluir(Long codUsuario) {

        buscarPorCod(codUsuario);

        usuarioRepository.excluir(codUsuario);
    }
}
package com.example.biblioteca.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.biblioteca.model.Usuario;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    private Long proximoCod = 1L;

    @Override
    public Usuario salvar(Usuario usuario) {

        usuario.setCodUsuario(proximoCod);
        proximoCod++;

        usuarios.add(usuario);

        return usuario;
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarios;
    }

    @Override
    public Usuario buscarPorCod(Long codUsuario) {

        for (Usuario usuario : usuarios) {

            if (usuario.getCodUsuario().equals(codUsuario)) {
                return usuario;
            }
        }

        return null;
    }

    @Override
    public void excluir(Long codUsuario) {

        Usuario usuario = buscarPorCod(codUsuario);

        usuarios.remove(usuario);
    }
}
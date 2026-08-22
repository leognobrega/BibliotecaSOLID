package com.example.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.biblioteca.model.Usuario;
import com.example.biblioteca.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarTodos();
    }

    @GetMapping("/{codUsuario}")
    public Usuario buscarPorCod(@PathVariable Long codUsuario) {
        return usuarioService.buscarPorCod(codUsuario);
    }

    @PostMapping
    public Usuario cadastrar(@RequestBody Usuario usuario) {
        return usuarioService.cadastrar(usuario);
    }

    @DeleteMapping("/{codUsuario}")
    public void excluir(@PathVariable Long codUsuario) {
        usuarioService.excluir(codUsuario);
    }
}
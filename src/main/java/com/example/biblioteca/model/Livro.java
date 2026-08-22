package com.example.biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Livro {

    private Long codLivro;
    private String titulo;
    private String autor;
    private String isbn;
    private Boolean disponivel;
}

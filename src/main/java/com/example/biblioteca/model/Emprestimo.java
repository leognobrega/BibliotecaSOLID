package com.example.biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Emprestimo {

    private Long codEmprestimo;
    private Long codIdAluno;
    private Long codIdLivro;
    private Boolean ativo;

}

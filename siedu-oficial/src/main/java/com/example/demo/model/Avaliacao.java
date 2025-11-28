package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int participacao;
    private int responsabilidade;
    private int sociabilidade;

    private String comentario;

    @ManyToOne
    private Aluno aluno;
}

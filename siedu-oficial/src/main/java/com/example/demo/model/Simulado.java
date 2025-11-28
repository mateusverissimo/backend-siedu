package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Simulado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String disciplina;

    @OneToMany(mappedBy = "simulado", cascade = CascadeType.ALL)
    private List<Questao> questoes;
}

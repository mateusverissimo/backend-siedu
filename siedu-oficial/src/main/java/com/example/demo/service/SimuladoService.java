package com.example.demo.service;

import com.example.demo.model.Simulado;
import com.example.demo.repository.SimuladoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SimuladoService {

    private final SimuladoRepository repo;

    public SimuladoService(SimuladoRepository repo) {
        this.repo = repo;
    }

    public List<Simulado> listar() {
        return repo.findAll();
    }

    public Simulado salvar(Simulado s) {
        return repo.save(s);
    }

    public Simulado buscar(Long id) {
        return repo.findById(id).orElse(null);
    }
}

package com.example.demo.service;

import com.example.demo.model.Questao;
import com.example.demo.repository.QuestaoRepository;
import org.springframework.stereotype.Service;

@Service
public class QuestaoService {

    private final QuestaoRepository repo;

    public QuestaoService(QuestaoRepository repo) {
        this.repo = repo;
    }

    public Questao salvar(Questao q) {
        return repo.save(q);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }
}

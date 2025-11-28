package com.example.demo.controller;

import com.example.demo.model.Questao;
import com.example.demo.service.QuestaoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/questoes")
@CrossOrigin(origins = "*")
public class QuestaoController {

    private final QuestaoService service;

    public QuestaoController(QuestaoService service) {
        this.service = service;
    }

    @PostMapping
    public Questao salvar(@RequestBody Questao q) {
        return service.salvar(q);
    }
}

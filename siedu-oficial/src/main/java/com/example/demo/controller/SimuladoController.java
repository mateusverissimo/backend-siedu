package com.example.demo.controller;

import com.example.demo.model.Questao;
import com.example.demo.model.Simulado;
import com.example.demo.service.QuestaoService;
import com.example.demo.service.SimuladoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/simulados")
@CrossOrigin(origins = "*")
public class SimuladoController {

    private final SimuladoService simuladoService;
    private final QuestaoService questaoService;

    public SimuladoController(SimuladoService s, QuestaoService q) {
        this.simuladoService = s;
        this.questaoService = q;
    }

    @GetMapping
    public List<Simulado> listar() {
        return simuladoService.listar();
    }

    @PostMapping
    public Simulado criarSimulado(@RequestBody Simulado s) {
        return simuladoService.salvar(s);
    }

    @GetMapping("/{id}/questoes")
    public List<Questao> listarQuestoes(@PathVariable Long id) {
        Simulado simulado = simuladoService.buscar(id);
        return simulado.getQuestoes();
    }

    @PostMapping("/{id}/questoes")
    public Questao adicionarQuestao(@PathVariable Long id, @RequestBody Questao q) {
        Simulado simulado = simuladoService.buscar(id);
        q.setSimulado(simulado);
        return questaoService.salvar(q);
    }

    @DeleteMapping("/questoes/{id}")
    public void deletarQuestao(@PathVariable Long id) {
        questaoService.deletar(id);
    }
}

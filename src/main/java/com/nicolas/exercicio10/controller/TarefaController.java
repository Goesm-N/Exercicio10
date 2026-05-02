package com.nicolas.exercicio10.controller;


import com.nicolas.exercicio10.models.Tarefa;
import com.nicolas.exercicio10.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Tarefa")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public Tarefa Criar(@RequestBody Tarefa tarefa){
        return tarefaService.Criar(tarefa);
    }

    @GetMapping
    public List<Tarefa> Listar(){
        return tarefaService.Listar();
    }

    @GetMapping("/{id}")
    public Tarefa BuscarPorId(@PathVariable Long id){
        return tarefaService.BuscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void Excluir(@PathVariable Long id){
        tarefaService.Excluir(id);
    }
}

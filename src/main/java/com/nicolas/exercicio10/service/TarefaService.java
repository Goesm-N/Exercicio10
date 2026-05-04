package com.nicolas.exercicio10.service;

import com.nicolas.exercicio10.entity.Tarefa;
import com.nicolas.exercicio10.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public Tarefa Criar(Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    public List<Tarefa> Listar(){
        return tarefaRepository.findAll();
    }

    public Tarefa BuscarPorId(Long id){
        return tarefaRepository.findById(id).orElse(null);
    }

    public void  Excluir(Long id){
        tarefaRepository.deleteById(id);
    }
}

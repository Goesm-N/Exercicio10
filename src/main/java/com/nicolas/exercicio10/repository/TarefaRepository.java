package com.nicolas.exercicio10.repository;

import com.nicolas.exercicio10.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}

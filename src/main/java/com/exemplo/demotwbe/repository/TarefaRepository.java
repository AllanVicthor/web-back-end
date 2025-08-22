package com.exemplo.demotwbe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.demotwbe.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}

package com.gerenciador.tarefas.repository;

import com.gerenciador.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Metodos CRUD basicos ja vem inclusos pelo JpaRepository
}
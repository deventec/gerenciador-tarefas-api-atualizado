package com.gerenciador.tarefas.dto;

import com.gerenciador.tarefas.model.Tarefa;

public record TarefaResponseDTO(
    Long id,
    String titulo,
    String descricao,
    boolean concluida
) {
    public static TarefaResponseDTO deEntity(Tarefa tarefa) {
        return new TarefaResponseDTO(tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.isConcluida());
    }
}
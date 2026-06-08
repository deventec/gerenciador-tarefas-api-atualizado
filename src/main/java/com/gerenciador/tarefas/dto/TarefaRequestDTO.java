package com.gerenciador.tarefas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TarefaRequestDTO(
    @NotBlank(message = "O titulo da tarefa e obrigatorio.")
    @Size(min = 3, max = 100, message = "O titulo deve conter entre 3 e 100 caracteres.")
    String titulo,

    String descricao,

    boolean concluida
) {}
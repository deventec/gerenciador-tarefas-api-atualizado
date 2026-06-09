package com.gerenciador.tarefas.controller;

import com.gerenciador.tarefas.dto.TarefaRequestDTO;
import com.gerenciador.tarefas.dto.TarefaResponseDTO;
import com.gerenciador.tarefas.service.TarefaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tarefas")
@Tag(name = "Tarefas", description = "Endpoints para o gerenciamento de tarefas pessoais")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    @Operation(summary = "Listar todas as tarefas", description = "Retorna uma lista contendo todas as tarefas cadastradas.")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso.")
    public ResponseEntity<List<TarefaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(tarefaService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tarefa por ID", description = "Retorna os detalhes de uma tarefa específica baseada no ID informado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tarefa encontrada com sucesso."),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada para o ID fornecido.")
    })
    public ResponseEntity<TarefaResponseDTO> buscarPorId(@PathVariable("id") Long id) { // Corrigido aqui
        return ResponseEntity.ok(tarefaService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Criar uma nova tarefa", description = "Cadastra uma nova tarefa no sistema com validação de campos.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Tarefa criada com sucesso."),
        @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos.")
    })
    public ResponseEntity<TarefaResponseDTO> criarTarefa(@Valid @RequestBody TarefaRequestDTO dto) {
        TarefaResponseDTO novaTarefa = tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar uma tarefa existente", description = "Atualiza os dados de uma tarefa existente com base no ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso."),
        @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos."),
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada para atualização.")
    })
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(@PathVariable("id") Long id, @Valid @RequestBody TarefaRequestDTO dto) { // Corrigido aqui
        TarefaResponseDTO tarefaAtualizada = tarefaService.atualizarTarefa(id, dto);
        return ResponseEntity.ok(tarefaAtualizada);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar uma tarefa", description = "Remove permanentemente uma tarefa do sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Tarefa deletada com sucesso (No Content)."), // Corrigido de "24" para "204"
        @ApiResponse(responseCode = "404", description = "Tarefa não encontrada para exclusão.")
    })
    public ResponseEntity<Void> deletarTarefa(@PathVariable("id") Long id) { // Corrigido aqui
        tarefaService.deletarTarefa(id);
        return ResponseEntity.noContent().build();
    }
}
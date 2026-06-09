package com.gerenciador.tarefas.exception;

import io.swagger.v3.oas.annotations.Hidden; // IMPORTANTE: Importar o Hidden do Swagger
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Hidden // Diz ao Swagger para ignorar esta classe inteira na geração do JSON
public class GlobalExceptionHandler {

    // Trata erros de IDs nao encontrados (Status 404)
    @ExceptionHandler(ResourceNotFoundException.class)
    @Hidden // Reforço para o Swagger ignorar o método
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problemDetail.setTitle("Recurso Não Encontrado");
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

    // Trata falhas nas validacoes do DTO (@NotBlank, @Size) (Status 400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @Hidden // Reforço para o Swagger ignorar o método
    public ProblemDetail handleValidationErrors(MethodArgumentNotValidException ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Campos inválidos ou ausentes no corpo da requisição.");
        problemDetail.setTitle("Erro de Validação");
        problemDetail.setProperty("timestamp", Instant.now());

        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            erros.put(error.getField(), error.getDefaultMessage())
        );
        problemDetail.setProperty("erros", erros);

        return problemDetail;
    }

    // CAPTURA GLOBAL: Trata qualquer outra exceção não esperada (Status 500)
    @ExceptionHandler(Exception.class)
    @Hidden // Reforço para o Swagger ignorar o método
    public ProblemDetail handleGeneralException(Exception ex) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Ocorreu um erro interno inesperado no servidor.");
        problemDetail.setTitle("Erro Interno do Servidor");
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }
}
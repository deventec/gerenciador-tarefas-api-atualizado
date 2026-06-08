package com.gerenciador.tarefas.exception;

public class ResourceNotFoundException extends RuntimeException {
    
    // Adicionei esta linha para eliminar o aviso da IDE
    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
package com.tp3.crud.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Funcionario não encontrado
    @ExceptionHandler(FuncionarioNotFoundException.class)
    public ResponseEntity<String> handleFuncionarioNotFound(FuncionarioNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    // 2. Validação @Valid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(errors);
    }

    // 3. JSON mal formatado ou tipos inválidos
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleJsonParseError(HttpMessageNotReadableException ex) {
        String mensagem = "JSON inválido: verifique a sintaxe e os tipos dos campos.";

        // Se for InvalidFormatException, retorna mensagem detalhada
        if (ex.getCause() instanceof InvalidFormatException invalidFormat) {
            String campo = invalidFormat.getPath().get(0).getFieldName();
            Object valorRecebido = invalidFormat.getValue();
            String tipoEsperado = invalidFormat.getTargetType().getSimpleName();

            mensagem = "Campo '" + campo + "' recebeu valor inválido '" +
                    valorRecebido + "'. Esperado tipo: " + tipoEsperado + ".";
        }

        return ResponseEntity.badRequest().body(mensagem);
    }
}

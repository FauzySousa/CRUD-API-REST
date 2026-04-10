package com.fauzydev.crud.exception.handler;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fauzydev.crud.exception.custom.UserAlreadyExistsException;
import com.fauzydev.crud.exception.custom.UserNotFoundException;
import com.fauzydev.crud.exception.dtoexception.ErroResponse;
import com.fauzydev.crud.exception.dtoexception.ValidacaoNegocio;

@ControllerAdvice
public class HandlerException {

    private List<String> extrairErros(MethodArgumentNotValidException ex) {

        return ex.getBindingResult().getFieldErrors().stream()
                .map(err -> String.format("%s: %s", err.getField(), err.getDefaultMessage())).toList();
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErroResponse> handlerUsuarioNaoEncontrado(UserNotFoundException ex) {
        
         ErroResponse erro = new ErroResponse(
                "USER_NOT_FOUD",
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                OffsetDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErroResponse> handlerUsuarioJaExiste(UserAlreadyExistsException ex) {

        ErroResponse erro = new ErroResponse(
                "USUARIO_JA_EXISTE",
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                OffsetDateTime.now());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidacaoNegocio> handlerValidacaoNegocio(MethodArgumentNotValidException ex) {

        ValidacaoNegocio response = new ValidacaoNegocio(
                "VALIDATION_ERRO",
                "Erro de validação nos campos",
                HttpStatus.BAD_REQUEST.value(),
                OffsetDateTime.now(),
                extrairErros(ex));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handlerGeneric(Exception ex) {
        
        ErroResponse erro = new ErroResponse(
                "INTRENAL_SERVER_ERROR",
                "Erro interno inesperado",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                OffsetDateTime.now());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}

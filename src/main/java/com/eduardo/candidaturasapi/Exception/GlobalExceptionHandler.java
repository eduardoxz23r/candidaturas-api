package com.eduardo.candidaturasapi.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(CandidaturaNaoEncontradaException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String exception(CandidaturaNaoEncontradaException ex) {
        return ex.getMessage();
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String tratarException(MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String tratarExceptionHttp(HttpMessageNotReadableException ex) {
        return "JSON inválido. Confira o formato dos campos e use um status válido: ENVIADA, ENTREVISTA, REJEITADA ou APROVADA.";
    }
}

package com.eduardo.candidaturasapi.exception;

public class CandidaturaNaoEncontradaException extends IllegalArgumentException {
    public CandidaturaNaoEncontradaException() {
        super("Candidatura não encontrada!");
    }
}

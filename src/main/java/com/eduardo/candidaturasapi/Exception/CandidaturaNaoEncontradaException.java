package com.eduardo.candidaturasapi.Exception;

public class CandidaturaNaoEncontradaException extends IllegalArgumentException {
    public CandidaturaNaoEncontradaException() {
        super("Candidatura não encontrada!");
    }
}

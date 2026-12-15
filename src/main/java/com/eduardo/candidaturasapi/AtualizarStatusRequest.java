package com.eduardo.candidaturasapi;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Valid
public record AtualizarStatusRequest(
        @NotNull(message = "O Status é obrigatório!") StatusCandidatura statusCandidatura) {
}

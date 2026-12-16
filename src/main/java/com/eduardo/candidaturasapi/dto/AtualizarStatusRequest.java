package com.eduardo.candidaturasapi.dto;

import com.eduardo.candidaturasapi.model.StatusCandidatura;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Valid
public record AtualizarStatusRequest(
        @NotNull(message = "O Status é obrigatório!") StatusCandidatura statusCandidatura) {
}

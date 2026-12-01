package com.eduardo.candidaturasapi;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Valid
public record CandidaturaRequest(@NotBlank(message = "Não é permitido o nome da empresa vazio!") @Size(max = 30) String empresa,
                                 @NotBlank(message = "Não é permitido o cargo vazio!") @Size(max = 100) String cargo,
                                 @NotNull(message = "O Status é obrigatório!") StatusCandidatura status,
                                 @NotNull(message = "A data é obrigatória!") LocalDate dataCandidatura,
                                 @NotBlank(message = "Não é permitido o link vazio!") @Size(max = 255) String linkVaga) {
}

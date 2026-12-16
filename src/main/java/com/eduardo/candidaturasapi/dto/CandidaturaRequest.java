package com.eduardo.candidaturasapi.dto;

import com.eduardo.candidaturasapi.model.StatusCandidatura;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Valid
public record CandidaturaRequest(@NotBlank(message = "Não é permitido o nome da empresa vazio!") @Size(max = 30, message = "O nome da empresa deve ter no máximo 30 caracteres!") String empresa,
                                 @NotBlank(message = "Não é permitido o cargo vazio!") @Size(max = 100, message = "O cargo deve ter no máximo 100 caracteres!") String cargo,
                                 @NotNull(message = "O Status é obrigatório!") StatusCandidatura status,
                                 @NotNull(message = "A data é obrigatória!") LocalDate dataCandidatura,
                                 @NotBlank(message = "Não é permitido o link vazio!") @Size(max = 255, message = "O link da vaga deve ter no máximo 255 caracteres!") String linkVaga) {
}

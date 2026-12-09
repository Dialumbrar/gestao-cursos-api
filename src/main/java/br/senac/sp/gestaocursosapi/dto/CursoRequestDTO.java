package br.senac.sp.gestaocursosapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CursoRequestDTO(
        @NotBlank(message = "O título é obrigatório")
        @Size(min = 3, message = "O título deve ter no mínimo 3 caracteres")
        String titulo,

        @NotNull(message = "A carga horária é obrigatória")
        @Positive(message = "A carga horária deve ser maior que zero")
        Integer cargaHoraria,

        @NotNull(message = "O status ativo é obrigatório")
        Boolean ativo
) {}
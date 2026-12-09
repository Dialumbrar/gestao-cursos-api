package br.senac.sp.gestaocursosapi.dto;

public record CursoResponseDTO(
        Long id,
        String titulo,
        Integer cargaHoraria,
        Boolean ativo
) {}
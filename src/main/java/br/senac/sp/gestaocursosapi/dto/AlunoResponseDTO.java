package br.senac.sp.gestaocursosapi.dto;

public record AlunoResponseDTO(
        Long id,
        String nome,
        String email
) {}
package br.senac.sp.gestaocursosapi.dto;

import java.time.LocalDate;

public record MatriculaResponseDTO(
        Long id,
        LocalDate dataMatricula,
        AlunoResumoDTO aluno,
        CursoResumoDTO curso
) {}
package br.senac.sp.gestaocursosapi.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErroRespostaDTO(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        Map<String, String> camposInvalidos
) {}
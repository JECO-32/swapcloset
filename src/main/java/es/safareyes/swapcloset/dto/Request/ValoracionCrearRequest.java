package es.safareyes.swapcloset.dto.Request;

import jakarta.validation.constraints.*;

public record ValoracionCrearRequest(

        @NotNull(message = "La puntuación es obligatoria")
        @Min(value = 1, message = "La puntuación mínima es 1")
        @Max(value = 5, message = "La puntuación máxima es 5")
        Integer puntuacion,

        @Size(max = 1000, message = "Máximo 1000 caracteres")
        String comentario

) {}
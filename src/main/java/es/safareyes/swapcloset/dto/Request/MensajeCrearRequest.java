package es.safareyes.swapcloset.dto.Request;

import jakarta.validation.constraints.*;

public record MensajeCrearRequest(
        @NotBlank(message = "El mensaje es obligatorio")
        @Size(max = 1000, message = "Máximo 1000 caracteres")
        String contenido

) {}
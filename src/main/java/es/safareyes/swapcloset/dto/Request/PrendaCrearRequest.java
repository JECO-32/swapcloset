package es.safareyes.swapcloset.dto.Request;

import es.safareyes.swapcloset.Modelos.EstadoConservacion;
import jakarta.validation.constraints.*;

public record PrendaCrearRequest(

        @NotNull(message = "La categoría es obligatoria")
        @Positive(message = "El ID de categoría debe ser positivo")
        Integer idCategoria,

        @NotBlank(message = "El título es obligatorio")
        @Size(max = 120, message = "Máximo 120 caracteres")
        String titulo,

        String descripcion,

        @Size(max = 80, message = "Máximo 80 caracteres")
        String marca,

        @Size(max = 30, message = "Máximo 30 caracteres")
        String talla,

        @NotNull(message = "El estado de conservación es obligatorio")
        EstadoConservacion estadoConservacion,

        @NotNull(message = "Debes indicar si permite préstamo")
        Boolean permitePrestamo,

        @NotNull(message = "Debes indicar si permite intercambio")
        Boolean permiteIntercambio

) {}
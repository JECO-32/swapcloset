package es.safareyes.swapcloset.dto.Request;

import es.safareyes.swapcloset.Modelos.EstadoConservacion;
import jakarta.validation.constraints.*;

public record PrendaActualizarRequest(

        @Positive(message = "La categoría debe tener un ID positivo")
        Integer idCategoria,

        @Size(max = 120, message = "Máximo 120 caracteres")
        @Pattern(regexp = "(?s).*\\S.*",
                message = "El título no puede estar vacío")
        String titulo,

        String descripcion,

        @Size(max = 80, message = "Máximo 80 caracteres")
        String marca,

        @Size(max = 30, message = "Máximo 30 caracteres")
        String talla,

        EstadoConservacion estadoConservacion,

        Boolean permitePrestamo,

        Boolean permiteIntercambio

) {}
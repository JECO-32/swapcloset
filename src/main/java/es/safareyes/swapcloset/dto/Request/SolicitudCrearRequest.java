package es.safareyes.swapcloset.dto.Request;

import es.safareyes.swapcloset.Modelos.TipoSolicitud;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record SolicitudCrearRequest(

        @NotNull(message = "La prenda solicitada es obligatoria")
        @Positive(message = "El ID debe ser positivo")
        Integer idPrendaSolicitada,

        @Positive(message = "El ID debe ser positivo")
        Integer idPrendaOfrecida,

        @NotNull(message = "El tipo de solicitud es obligatorio")
        TipoSolicitud tipoSolicitud,

        LocalDate fechaInicio,

        LocalDate fechaFin

) {}
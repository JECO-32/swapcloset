package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Response.ActividadMesResponse;
import java.time.LocalDateTime;
import java.util.List;

public interface InformeConsultaServiceImpl {

    List<ActividadMesResponse> actividad(
            LocalDateTime desde,
            LocalDateTime hasta
    );
}
package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Request.*;
import es.safareyes.swapcloset.dto.Response.SolicitudResponse;

public interface SolicitudesEscrituraServiceImpl {

    SolicitudResponse crear(
            Integer perfilId,
            SolicitudCrearRequest request
    );

    SolicitudResponse cambiarEstado(
            Integer id,
            Integer perfilId,
            SolicitudEstadoRequest request
    );
}
package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Request.*;
import es.safareyes.swapcloset.dto.Response.PrendaResponse;

public interface PrendaEscrituraServiceImpl {

    PrendaResponse crear(
            Integer perfilId,
            PrendaCrearRequest request
    );

    PrendaResponse actualizar(
            Integer id,
            Integer perfilId,
            PrendaActualizarRequest request
    );

    void retirar(Integer id, Integer perfilId);
}
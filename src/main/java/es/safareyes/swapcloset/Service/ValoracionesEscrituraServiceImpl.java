package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Request.ValoracionCrearRequest;
import es.safareyes.swapcloset.dto.Response.ValoracionResponse;

public interface ValoracionesEscrituraServiceImpl {

    ValoracionResponse valorar(
            Integer solicitudId,
            Integer perfilId,
            ValoracionCrearRequest request
    );
}
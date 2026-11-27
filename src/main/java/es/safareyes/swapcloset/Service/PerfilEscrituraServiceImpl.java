package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Request.PerfilActualizarRequest;
import es.safareyes.swapcloset.dto.Response.PerfilResponse;

public interface PerfilEscrituraServiceImpl {

    PerfilResponse actualizarMiPerfil(
            Integer perfilId,
            PerfilActualizarRequest request
    );
}


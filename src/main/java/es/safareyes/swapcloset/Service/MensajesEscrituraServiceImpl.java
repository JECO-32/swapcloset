package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Request.MensajeCrearRequest;
import es.safareyes.swapcloset.dto.Response.MensajeResponse;

public interface MensajesEscrituraServiceImpl {

    MensajeResponse enviar(
            Integer solicitudId,
            Integer perfilId,
            MensajeCrearRequest request
    );
}
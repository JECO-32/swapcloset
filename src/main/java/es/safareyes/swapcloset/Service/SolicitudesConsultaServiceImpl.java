package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.Modelos.EstadoSolicitud;
import es.safareyes.swapcloset.dto.Response.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SolicitudesConsultaServiceImpl {

    Page<SolicitudResponse> bandeja(
            Integer perfilId,
            String bandeja,
            EstadoSolicitud estado,
            Pageable pageable
    );

    Page<MensajeResponse> mensajes(
            Integer solicitudId,
            Integer perfilId,
            Pageable pageable
    );
}
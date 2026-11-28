package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.Mapper.MensajeMapper;
import es.safareyes.swapcloset.Mapper.SolicitudMapper;
import es.safareyes.swapcloset.Modelos.*;
import es.safareyes.swapcloset.dto.Response.*;
import es.safareyes.swapcloset.exception.*;
import es.safareyes.swapcloset.repositorios.*;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SolicitudesConsultaService implements SolicitudesConsultaServiceImpl {

    private final SolicitudesRepository solicitudesRepository;
    private final MensajesRepository mensajesRepository;
    private final PerfilRepository perfilRepository;
    private final SolicitudMapper solicitudMapper;
    private final MensajeMapper mensajeMapper;

    @Override
    public Page<SolicitudResponse> bandeja(
            Integer perfilId,
            String bandeja,
            EstadoSolicitud estado,
            Pageable pageable) {

        if (!perfilRepository.existsById(perfilId)) {
            throw new RecursoNoEncontradoException(
                    "No existe el perfil");
        }

        Page<Solicitudes> resultado;

        if ("enviadas".equalsIgnoreCase(bandeja)) {

            if (estado == null) {
                resultado = solicitudesRepository.findBySolicitanteId(
                        perfilId, pageable);
            } else {
                resultado = solicitudesRepository.findBySolicitanteIdAndEstado(
                        perfilId, estado, pageable);
            }

        } else if ("recibidas".equalsIgnoreCase(bandeja)) {

            resultado = solicitudesRepository.buscarRecibidas(
                    perfilId, estado, pageable);

        } else {

            throw new ReglaNegocioException(
                    "La bandeja debe ser enviadas o recibidas");
        }

        return resultado.map(solicitudMapper::toResponse);
    }

    @Override
    public Page<MensajeResponse> mensajes(
            Integer solicitudId,
            Integer perfilId,
            Pageable pageable) {

        Solicitudes solicitud = solicitudesRepository.findById(solicitudId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la solicitud"));

        if (!perfilRepository.existsById(perfilId)) {
            throw new RecursoNoEncontradoException(
                    "No existe el perfil");
        }

        boolean esSolicitante =
                solicitud.getSolicitante().getId().equals(perfilId);

        boolean esPropietario;

        if (solicitud.getTipoSolicitud() == TipoSolicitud.INTERCAMBIO
                && solicitud.getEstado() == EstadoSolicitud.FINALIZADA) {

            esPropietario = solicitud.getPrendaOfrecida() != null
                    && solicitud.getPrendaOfrecida()
                    .getPerfil().getId().equals(perfilId);

        } else {

            esPropietario = solicitud.getPrendaSolicitada()
                    .getPerfil().getId().equals(perfilId);
        }

        if (!esSolicitante && !esPropietario) {

            throw new ReglaNegocioException(
                    "No participas en esta solicitud");
        }

        return mensajesRepository
                .findBySolicitudIdOrderByEnviadoEnAsc(
                        solicitudId, pageable)
                .map(mensajeMapper::toResponse);
    }
}
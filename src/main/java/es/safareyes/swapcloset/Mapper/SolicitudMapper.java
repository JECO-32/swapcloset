package es.safareyes.swapcloset.Mapper;

import es.safareyes.swapcloset.Modelos.Solicitudes;
import es.safareyes.swapcloset.dto.Response.SolicitudResponse;

import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SolicitudMapper {

    @Mapping(target = "idSolicitante", source = "solicitante.id")
    @Mapping(
            target = "idPrendaSolicitada",
            source = "prendaSolicitada.id"
    )
    @Mapping(
            target = "idPrendaOfrecida",
            source = "prendaOfrecida.id"
    )
    SolicitudResponse toResponse(Solicitudes solicitud);

    List<SolicitudResponse> toResponseList(
            List<Solicitudes> solicitudes
    );
}

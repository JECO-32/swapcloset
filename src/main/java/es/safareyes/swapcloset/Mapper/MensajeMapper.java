package es.safareyes.swapcloset.Mapper;

import es.safareyes.swapcloset.Modelos.Mensajes;
import es.safareyes.swapcloset.dto.Response.MensajeResponse;

import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MensajeMapper {

    @Mapping(target = "idSolicitud", source = "solicitud.id")
    @Mapping(target = "idAutor", source = "autor.id")
    MensajeResponse toResponse(Mensajes mensaje);

    List<MensajeResponse> toResponseList(
            List<Mensajes> mensajes
    );
}

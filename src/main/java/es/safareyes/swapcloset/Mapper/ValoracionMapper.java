package es.safareyes.swapcloset.Mapper;

import es.safareyes.swapcloset.Modelos.Valoraciones;
import es.safareyes.swapcloset.dto.Response.ValoracionResponse;

import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ValoracionMapper {

    @Mapping(target = "idSolicitud", source = "solicitud.id")
    @Mapping(target = "idAutor", source = "autor.id")
    @Mapping(target = "idValorado", source = "valorado.id")
    ValoracionResponse toResponse(Valoraciones valoracion);

    List<ValoracionResponse> toResponseList(
            List<Valoraciones> valoraciones
    );
}

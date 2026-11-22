package es.safareyes.swapcloset.Mapper;

import es.safareyes.swapcloset.Modelos.Prenda;
import es.safareyes.swapcloset.dto.Request.PrendaCrearRequest;
import es.safareyes.swapcloset.dto.Request.PrendaActualizarRequest;
import es.safareyes.swapcloset.dto.Response.PrendaResponse;

import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrendaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "estadoPrenda", ignore = true)
    @Mapping(target = "fechaPublicacion", ignore = true)
    @Mapping(target = "fotos", ignore = true)
    Prenda toEntity(PrendaCrearRequest request);

    @Mapping(target = "idPerfil", source = "perfil.id")
    @Mapping(target = "idCategoria", source = "categoria.id")
    PrendaResponse toResponse(Prenda prenda);

    List<PrendaResponse> toResponseList(List<Prenda> prendas);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "estadoPrenda", ignore = true)
    @Mapping(target = "fechaPublicacion", ignore = true)
    @Mapping(target = "fotos", ignore = true)
    void actualizar(
            PrendaActualizarRequest request,
            @MappingTarget Prenda prenda
    );
}

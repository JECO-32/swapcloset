
package es.safareyes.swapcloset.Mapper;

import es.safareyes.swapcloset.Modelos.Estilos;
import es.safareyes.swapcloset.Modelos.Perfil;
import es.safareyes.swapcloset.dto.Request.PerfilActualizarRequest;
import es.safareyes.swapcloset.dto.Response.PerfilResponse;
import es.safareyes.swapcloset.dto.Response.PerfilPublicoDatosResponse;

import org.mapstruct.*;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface PerfilMapper {

    @Mapping(target = "username", source = "usuario.username")
    PerfilResponse toResponse(Perfil perfil);

    @Mapping(target = "username", source = "usuario.username")
    PerfilPublicoDatosResponse toPublicoResponse(Perfil perfil);

    List<PerfilResponse> toResponseList(List<Perfil> perfiles);

    default String estiloToString(Estilos estilo) {
        if (estilo == null) {
            return null;
        }

        return estilo.getNombre();
    }

    Set<String> estilosToString(Set<Estilos> estilos);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "fechaNacimiento", ignore = true)
    @Mapping(target = "creadoEn", ignore = true)
    @Mapping(target = "actualizadoEn", ignore = true)
    @Mapping(target = "estilos", ignore = true)
    void actualizar(
            PerfilActualizarRequest request,
            @MappingTarget Perfil perfil
    );
}

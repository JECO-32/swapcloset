package es.safareyes.swapcloset.Controller;

import es.safareyes.swapcloset.Modelos.EstadoSolicitud;
import es.safareyes.swapcloset.Service.SolicitudesConsultaService;
import es.safareyes.swapcloset.dto.Response.SolicitudResponse;
import es.safareyes.swapcloset.dto.Response.MensajeResponse;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/solicitudes")
@RequiredArgsConstructor
@Validated
public class SolicitudesConsultaController {

    private final SolicitudesConsultaService solicitudesConsultaService;

    @GetMapping
    public Page<SolicitudResponse> bandeja(

            @RequestParam
            @Positive(message = "El identificador del perfil debe ser positivo")
            Integer perfilId,

            @RequestParam(defaultValue = "enviadas")
            @Pattern(
                    regexp = "(?i)enviadas|recibidas",
                    message = "La bandeja debe ser enviadas o recibidas"
            )
            String bandeja,

            @RequestParam(required = false)
            EstadoSolicitud estado,

            @PageableDefault(
                    size = 10,
                    sort = "fechaCreacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return solicitudesConsultaService.bandeja(
                perfilId,
                bandeja,
                estado,
                pageable
        );
    }

    @GetMapping("/{id}/mensajes")
    public Page<MensajeResponse> mensajes(

            @PathVariable
            @Positive(message = "El identificador de la solicitud debe ser positivo")
            Integer id,

            @RequestParam
            @Positive(message = "El identificador del perfil debe ser positivo")
            Integer perfilId,

            @PageableDefault(size = 20)
            Pageable pageable) {

        return solicitudesConsultaService.mensajes(
                id,
                perfilId,
                pageable
        );
    }
}

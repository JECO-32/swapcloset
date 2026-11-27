package es.safareyes.swapcloset.Controller;

import es.safareyes.swapcloset.Modelos.EstadoConservacion;
import es.safareyes.swapcloset.Service.PrendaConsultaService;
import es.safareyes.swapcloset.dto.Response.PrendaResponse;
import es.safareyes.swapcloset.dto.Response.PrendaDetalleResponse;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/prendas")
@RequiredArgsConstructor
@Validated
public class PrendaConsultaController {

    private final PrendaConsultaService prendaConsultaService;

    @GetMapping
    public Page<PrendaResponse> buscar(

            @RequestParam(required = false)
            @Positive(message = "El identificador debe ser positivo")
            Integer idCategoria,

            @RequestParam(required = false)
            @Size(max = 30, message = "La talla no puede superar los 30 caracteres")
            String talla,

            @RequestParam(required = false)
            @Size(max = 80, message = "La marca no puede superar los 80 caracteres")
            String marca,

            @RequestParam(required = false)
            EstadoConservacion estadoConservacion,

            @RequestParam(required = false)
            Boolean permitePrestamo,

            @RequestParam(required = false)
            Boolean permiteIntercambio,

            @RequestParam(required = false)
            String texto,

            @PageableDefault(
                    size = 10,
                    sort = "fechaPublicacion",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return prendaConsultaService.buscar(
                idCategoria,
                talla,
                marca,
                estadoConservacion,
                permitePrestamo,
                permiteIntercambio,
                texto,
                pageable
        );
    }

    @GetMapping("/{id}")
    public PrendaDetalleResponse detalle(

            @PathVariable
            @Positive(message = "El identificador debe ser positivo")
            Integer id) {

        return prendaConsultaService.detalle(id);
    }
}

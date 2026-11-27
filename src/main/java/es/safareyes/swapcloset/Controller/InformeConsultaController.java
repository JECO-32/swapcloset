package es.safareyes.swapcloset.Controller;

import es.safareyes.swapcloset.Service.InformeConsultaService;
import es.safareyes.swapcloset.dto.Response.ActividadMesResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/informes")
@RequiredArgsConstructor
public class InformeConsultaController {

    private final InformeConsultaService informeConsultaService;

    @GetMapping("/actividad")
    public List<ActividadMesResponse> actividad(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime desde,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime hasta) {

        return informeConsultaService.actividad(desde, hasta);
    }
}

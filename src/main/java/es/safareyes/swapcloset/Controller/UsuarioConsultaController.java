package es.safareyes.swapcloset.Controller;

import es.safareyes.swapcloset.Service.UsuarioConsultaService;
import es.safareyes.swapcloset.dto.Response.PerfilPublicoResponse;

import jakarta.validation.constraints.Positive;

import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Validated
public class UsuarioConsultaController {

    private final UsuarioConsultaService usuarioConsultaService;

    @GetMapping("/afines")
    public List<PerfilPublicoResponse> afines(

            @RequestParam
            @Positive(message = "El identificador del perfil debe ser positivo")
            Integer perfilId) {

        return usuarioConsultaService.afines(perfilId);
    }

    @GetMapping("/{id}")
    public PerfilPublicoResponse detalle(

            @PathVariable
            @Positive(message = "El identificador debe ser positivo")
            Integer id) {

        return usuarioConsultaService.detalle(id);
    }
}

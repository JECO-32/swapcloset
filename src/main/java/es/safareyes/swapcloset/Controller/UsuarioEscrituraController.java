
package es.safareyes.swapcloset.Controller;

import es.safareyes.swapcloset.Service.PerfilEscrituraService;
import es.safareyes.swapcloset.dto.Request.PerfilActualizarRequest;
import es.safareyes.swapcloset.dto.Response.PerfilResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
@Validated
public class UsuarioEscrituraController {

    private final PerfilEscrituraService perfilEscrituraService;

    @PutMapping("/me")
    public ResponseEntity<PerfilResponse> actualizarMiPerfil(

            @RequestParam
            @Positive(message = "El identificador del perfil debe ser positivo")
            Integer perfilId,

            @Valid @RequestBody PerfilActualizarRequest request) {

        return ResponseEntity.ok(
                perfilEscrituraService.actualizarMiPerfil(
                        perfilId,
                        request
                )
        );
    }
}

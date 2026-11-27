
package es.safareyes.swapcloset.dto.Response;

import java.util.List;

public record PerfilPublicoResponse(
        PerfilPublicoDatosResponse perfil,
        Double reputacion,
        Long totalValoraciones,
        List<PrendaResponse> prendas

) {}

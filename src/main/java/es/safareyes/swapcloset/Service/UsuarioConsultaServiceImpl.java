package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.dto.Response.PerfilPublicoResponse;

import java.util.List;

public interface UsuarioConsultaServiceImpl {

    PerfilPublicoResponse detalle(Integer id);

    List<PerfilPublicoResponse> afines(Integer perfilId);
}
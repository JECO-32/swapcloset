package es.safareyes.swapcloset.Service;

import es.safareyes.swapcloset.Modelos.EstadoConservacion;
import es.safareyes.swapcloset.dto.Response.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PrendaConsultaServiceImpl {

    Page<PrendaResponse> buscar(
            Integer idCategoria,
            String talla,
            String marca,
            EstadoConservacion estadoConservacion,
            Boolean permitePrestamo,
            Boolean permiteIntercambio,
            String texto,
            Pageable pageable
    );

    PrendaDetalleResponse detalle(Integer id);

    List<CategoriaResponse> categorias();
}
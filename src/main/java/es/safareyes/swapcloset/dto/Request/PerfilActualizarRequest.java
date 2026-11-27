package es.safareyes.swapcloset.dto.Request;

import jakarta.validation.constraints.*;
import java.util.Set;

public record PerfilActualizarRequest(

        @Size(max = 80, message = "Nombre demasiado largo")
        String nombre,

        @Size(max = 80, message = "Primer apellido demasiado largo")
        String apellido1,

        @Size(max = 80, message = "Segundo apellido demasiado largo")
        String apellido2,

        @Size(max = 500, message = "Máximo 500 caracteres")
        String biografia,

        @Size(max = 100, message = "Nombre de ciudad demasiado largo")
        String ciudad,

        @Pattern(
                regexp = "XS|S|M|L|XL|XXL",
                message = "Talla de camiseta no válida"
        )
        String tallaCamiseta,

        @Pattern(
                regexp = "3[4-9]|4[0-9]|50",
                message = "La talla de pantalón debe estar entre 34 y 50"
        )
        String tallaPantalon,

        @Pattern(
                regexp = "3[5-9]|4[0-6]",
                message = "La talla de zapatos debe estar entre 35 y 46"
        )
        String tallaZapatos,

        @Size(min = 1, max = 5,
                message = "Debes seleccionar entre 1 y 5 estilos")
        Set<@NotNull @Positive Integer> idsEstilos

) {}
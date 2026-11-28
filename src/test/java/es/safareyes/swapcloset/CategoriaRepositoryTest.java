package es.safareyes.swapcloset;

import es.safareyes.swapcloset.Modelos.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
class CategoriaRepositoryTest extends BaseRepositoryTest {

    @Test
    void categoriasConPrendasDisponibles() {

        Perfil perfil = crearPerfil("categoria");
        Categoria categoria = crearCategoria("Categoria");

        crearPrenda(perfil, categoria,
                "Disponible", EstadoPrenda.DISPONIBLE);

        crearPrenda(perfil, categoria,
                "Borrador", EstadoPrenda.BORRADOR);

        crearPrenda(perfil, categoria,
                "Retirada", EstadoPrenda.RETIRADA);

        em.flush();
        em.clear();

        List<Object[]> resultado =
                categoriaRepository.categoriasConNumeroDisponibles();

        Object[] fila = resultado.stream()
                .filter(r -> categoria.getNombre().equals(r[1]))
                .findFirst()
                .orElseThrow();

        assertThat(((Number) fila[0]).intValue())
                .isEqualTo(categoria.getId());

        assertThat(fila[1])
                .isEqualTo(categoria.getNombre());

        assertThat(((Number) fila[2]).longValue())
                .isEqualTo(1L);
    }
}
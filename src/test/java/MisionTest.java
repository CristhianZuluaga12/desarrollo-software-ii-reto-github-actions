import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {
    @Test void protegeLaListaDeCargas() {
        var cargas = new ArrayList<>(List.of(400, 600));
        var mision = new Mision("Aurora", 1000, cargas);
        cargas.add(50);
        assertEquals(List.of(400, 600), mision.cargasKg());
    }
    // RETO: agreguen pruebas del evaluador; estas aún no están cubiertas.
}

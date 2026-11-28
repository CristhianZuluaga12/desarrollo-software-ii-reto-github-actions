import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class ReservasServiceTest {
    private final ReservasService servicio = new ReservasService();
    private final LocalDateTime diez = LocalDateTime.parse("2026-12-05T10:00");
    @Test void aceptaReservaValida() {
        servicio.reservar("cancha-1", diez, diez.plusHours(1));
        assertEquals(1, servicio.listar().size());
    }
    @Test void rechazaIntervaloInvertido() {
        assertThrows(IllegalArgumentException.class, () -> servicio.reservar("sala-1", diez, diez.minusHours(1)));
    }
    @Test void rechazaEspacioDesconocido() {
        assertThrows(IllegalArgumentException.class, () -> servicio.reservar("cancha-99", diez, diez.plusHours(1)));
    }
}

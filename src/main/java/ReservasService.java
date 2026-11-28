import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Servicio en memoria: los datos se pierden al detener el proceso. */
public class ReservasService {
    private final List<Reserva> reservas = new ArrayList<>();

    public synchronized Reserva reservar(String espacio, LocalDateTime inicio, LocalDateTime fin) {
        if (!List.of("cancha-1", "sala-1").contains(espacio)) {
            throw new IllegalArgumentException("Espacio desconocido");
        }
        if (inicio == null || fin == null || !inicio.isBefore(fin)) {
            throw new IllegalArgumentException("El inicio debe ser anterior al fin");
        }
        // Pendiente del challenge: impedir cruces de horario del mismo espacio.
        Reserva reserva = new Reserva(espacio, inicio, fin);
        reservas.add(reserva);
        return reserva;
    }

    public synchronized List<Reserva> listar() { return List.copyOf(reservas); }
}

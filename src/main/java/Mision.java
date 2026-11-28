import java.util.List;

/** Datos de una misión ficticia; pesos en kilogramos. */
public record Mision(String nombre, int capacidadKg, List<Integer> cargasKg) {
    public Mision { cargasKg = List.copyOf(cargasKg); }
}

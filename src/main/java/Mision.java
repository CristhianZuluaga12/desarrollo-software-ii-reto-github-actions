import java.util.List;

/** Datos de una misión ficticia; pesos en kilogramos. */
// Un record agrupa los datos de la misión y genera sus métodos de acceso.
public record Mision(String nombre, int capacidadKg, List<Integer> cargasKg) {
    // Creamos una copia que no cambia si la lista original se modifica.
    // List.copyOf también rechaza una lista nula o elementos nulos.
    public Mision { cargasKg = List.copyOf(cargasKg); }
}

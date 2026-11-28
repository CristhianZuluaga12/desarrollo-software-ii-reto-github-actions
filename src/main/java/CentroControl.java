import java.util.Arrays;

/** Consola: nombre, capacidad y cero o más pesos en kilogramos. */
public class CentroControl {
    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--galeria")) {
            try { System.out.println(new GaleriaNasa(GaleriaNasa.GALERIA).consultar()); }
            catch (java.io.IOException e) { System.err.println("No se pudo consultar la galería NASA."); System.exit(3); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); System.err.println("Consulta interrumpida."); System.exit(3); }
            return;
        }
        if (args.length < 2) {
            System.err.println("Uso: CentroControl NOMBRE CAPACIDAD_KG [PESO_KG ...] | --galeria");
            System.exit(2);
        }
        try {
            int capacidad = Integer.parseInt(args[1]);
            var cargas = Arrays.stream(args).skip(2).map(Integer::parseInt).toList();
            var mision = new Mision(args[0], capacidad, cargas);
            boolean aceptada = new EvaluadorMision().puedeDespegar(mision);
            System.out.println("Misión: " + mision.nombre());
            System.out.println(aceptada ? "APROBADA" : "RECHAZADA: capacidad superada");
        } catch (NumberFormatException e) {
            System.err.println("La capacidad y los pesos deben ser números enteros.");
            System.exit(2);
        } catch (IllegalArgumentException e) {
            System.err.println("Datos inválidos: " + e.getMessage());
            System.exit(2);
        } catch (UnsupportedOperationException e) {
            System.err.println(e.getMessage());
            System.exit(2);
        }
    }
}

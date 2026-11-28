// Estas clases permiten crear solicitudes HTTP y manejar posibles errores.
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Consulta una galería informativa; sus datos no deciden la regla de carga. */
public class GaleriaNasa {
    // Dirección pública de búsqueda: pide hasta tres imágenes relacionadas con Apollo.
    public static final URI GALERIA = URI.create(
        "https://images-api.nasa.gov/search?q=apollo&media_type=image&page_size=3");
    // Recibimos la dirección para poder usar la API real o un servidor de prueba.
    private final URI direccion;
    // HttpClient administra la conexión; fijamos un tiempo máximo para conectarnos.
    private final HttpClient cliente = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(5)).build();
    // El constructor guarda la dirección que consultará este cliente.
    public GaleriaNasa(URI direccion) { this.direccion = direccion; }
    // La consulta puede fallar por red o ser interrumpida; quien la llama decide cómo responder.
    public String consultar() throws IOException, InterruptedException {
        // Construimos una solicitud GET y limitamos el tiempo de espera de la operación.
        var solicitud = HttpRequest.newBuilder(direccion).timeout(Duration.ofSeconds(8)).GET().build();
        // Enviamos la solicitud y recibimos el cuerpo de la respuesta como texto.
        var respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
        // Solo aceptamos una respuesta HTTP 200; otros códigos se informan como fallo.
        if (respuesta.statusCode() != 200) throw new IOException("Galería no disponible");
        // Devolvemos el JSON tal como llega; aquí no extraemos campos individuales.
        return respuesta.body();
    }
}

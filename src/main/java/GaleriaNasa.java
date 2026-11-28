import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Consulta una galería informativa; sus datos no deciden la regla de carga. */
public class GaleriaNasa {
    public static final URI GALERIA = URI.create(
        "https://images-api.nasa.gov/search?q=apollo&media_type=image&page_size=3");
    private final URI direccion;
    private final HttpClient cliente = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(5)).build();
    public GaleriaNasa(URI direccion) { this.direccion = direccion; }
    public String consultar() throws IOException, InterruptedException {
        var solicitud = HttpRequest.newBuilder(direccion).timeout(Duration.ofSeconds(8)).GET().build();
        var respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
        if (respuesta.statusCode() != 200) throw new IOException("Galería no disponible");
        return respuesta.body();
    }
}

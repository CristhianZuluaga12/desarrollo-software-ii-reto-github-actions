import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Consulta información pública de Open-Meteo para Tuluá. */
public class ClimaClient {
    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5)).build();
    private final URI direccion;

    public ClimaClient(URI direccion) { this.direccion = direccion; }

    public String consultar() throws IOException, InterruptedException {
        HttpRequest solicitud = HttpRequest.newBuilder(direccion)
                .timeout(Duration.ofSeconds(8)).GET().build();
        HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
        if (respuesta.statusCode() != 200) throw new IOException("El servicio de clima no respondió correctamente");
        return respuesta.body();
    }
}

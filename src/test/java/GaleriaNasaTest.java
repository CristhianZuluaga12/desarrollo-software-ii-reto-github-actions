import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GaleriaNasaTest {
    // Usamos un servidor local para que esta prueba no dependa de la API ni de internet.
    @Test void consultaUnServidorSimuladoSinInternet() throws Exception {
        // El puerto 0 permite al sistema elegir un puerto disponible.
        HttpServer servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        // La ruta / responde con un JSON controlado por la prueba.
        servidor.createContext("/", e -> {
            byte[] respuesta = "{\"items\":[]}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, respuesta.length);
            try (var salida = e.getResponseBody()) { salida.write(respuesta); }
        });
        // Iniciamos el servidor antes de que el cliente haga la solicitud.
        servidor.start();
        try {
            // Construimos la dirección local con el puerto asignado.
            URI direccion = URI.create("http://127.0.0.1:" + servidor.getAddress().getPort() + "/");
            // Comprobamos que el cliente devuelve exactamente el cuerpo recibido.
            assertEquals("{\"items\":[]}", new GaleriaNasa(direccion).consultar());
        // finally libera el servidor incluso si la comprobación falla.
        } finally { servidor.stop(0); }
    }
}

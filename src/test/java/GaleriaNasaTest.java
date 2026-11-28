import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GaleriaNasaTest {
    @Test void consultaUnServidorSimuladoSinInternet() throws Exception {
        HttpServer servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        servidor.createContext("/", e -> {
            byte[] respuesta = "{\"items\":[]}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, respuesta.length);
            try (var salida = e.getResponseBody()) { salida.write(respuesta); }
        });
        servidor.start();
        try {
            URI direccion = URI.create("http://127.0.0.1:" + servidor.getAddress().getPort() + "/");
            assertEquals("{\"items\":[]}", new GaleriaNasa(direccion).consultar());
        } finally { servidor.stop(0); }
    }
}

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClimaClientTest {
    @Test void recibeRespuestaSinDependerDeInternet() throws Exception {
        HttpServer simulador = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        simulador.createContext("/", e -> {
            byte[] body = "{\"temperatura\":22}".getBytes(StandardCharsets.UTF_8);
            e.sendResponseHeaders(200, body.length);
            try (var out = e.getResponseBody()) { out.write(body); }
        });
        simulador.start();
        try {
            var cliente = new ClimaClient(URI.create("http://127.0.0.1:" + simulador.getAddress().getPort() + "/"));
            assertEquals("{\"temperatura\":22}", cliente.consultar());
        } finally { simulador.stop(0); }
    }
}

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class ReservasApp {
    private static final ReservasService servicio = new ReservasService();
    private static final ClimaClient clima = new ClimaClient(URI.create(
            "https://api.open-meteo.com/v1/forecast?latitude=4.08&longitude=-76.2&current=temperature_2m,precipitation&timezone=America%2FBogota"));

    public static void main(String[] args) throws IOException {
        int puerto = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", puerto), 0);
        servidor.createContext("/espacios", e -> responder(e, 200, "cancha-1\nsala-1\n", "text/plain"));
        servidor.createContext("/clima", e -> {
            try { responder(e, 200, clima.consultar(), "application/json"); }
            catch (IOException ex) { responder(e, 503, "Servicio de clima no disponible", "text/plain"); }
            catch (InterruptedException ex) { Thread.currentThread().interrupt(); responder(e, 503, "Consulta interrumpida", "text/plain"); }
        });
        servidor.createContext("/reservas", e -> {
            if (e.getRequestMethod().equals("GET")) {
                responder(e, 200, servicio.listar().toString(), "text/plain");
            } else if (e.getRequestMethod().equals("POST")) {
                try {
                    Map<String,String> p = parametros(e.getRequestURI().getRawQuery());
                    Reserva r = servicio.reservar(p.get("espacio"), LocalDateTime.parse(p.get("inicio")), LocalDateTime.parse(p.get("fin")));
                    responder(e, 201, r.toString(), "text/plain");
                } catch (RuntimeException ex) { responder(e, 400, "Datos inválidos o reserva rechazada", "text/plain"); }
            } else { responder(e, 405, "Método no permitido", "text/plain"); }
        });
        servidor.start();
        System.out.println("Servidor de reservas iniciado en puerto " + puerto);
    }

    private static Map<String,String> parametros(String query) {
        if (query == null) throw new IllegalArgumentException("Faltan parámetros");
        return Arrays.stream(query.split("&")).map(p -> p.split("=", 2))
                .filter(p -> p.length == 2)
                .collect(Collectors.toMap(p -> URLDecoder.decode(p[0], StandardCharsets.UTF_8),
                        p -> URLDecoder.decode(p[1], StandardCharsets.UTF_8)));
    }

    private static void responder(HttpExchange e, int codigo, String texto, String tipo) throws IOException {
        byte[] bytes = texto.getBytes(StandardCharsets.UTF_8);
        e.getResponseHeaders().set("Content-Type", tipo + "; charset=utf-8");
        e.sendResponseHeaders(codigo, bytes.length);
        try (var salida = e.getResponseBody()) { salida.write(bytes); }
    }
}

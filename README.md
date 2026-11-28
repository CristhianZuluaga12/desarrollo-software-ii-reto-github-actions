# Challenge de Desarrollo de Software II: reservas y clima

Proyecto inicial de un reto de **180 minutos**. Lean primero [CHALLENGE.md](CHALLENGE.md), donde están las instrucciones completas, tiempos, comandos y evidencias.

La aplicación Java 21 permite consultar dos espacios, registrar reservas en memoria y consultar el clima de Tuluá mediante la API pública [Open-Meteo](https://open-meteo.com/en/docs). No se necesita clave. El clima es información adicional: no decide si una reserva se acepta. No hay base de datos ni persistencia: al reiniciar se borran las reservas.

## Estado inicial

- `ReservasService` valida el espacio y que el inicio sea anterior al fin, pero **todavía permite reservas que se cruzan**.
- `ClimaClient` hace una solicitud HTTP real; `/clima` devuelve la respuesta JSON sin procesarla y responde 503 ante fallos de conexión o respuesta HTTP distinta de 200.
- Existen pruebas iniciales; crear el workflow de GitHub Actions es parte del reto. La prueba del cliente utiliza un servidor local simulado, sin depender de la API externa.
- **El Dockerfile es parte del reto; `/health` es una extensión opcional.**

## Ejecutar el proyecto inicial

Requisitos: Java 21 y acceso a internet para descargar Gradle y dependencias la primera vez. En macOS/Linux, desde la raíz:

```bash
chmod +x gradlew
./gradlew clean test
./gradlew classes
java -cp build/classes/java/main ReservasApp
```

En Windows usen `gradlew.bat clean test` y `gradlew.bat classes`. En otra terminal consulten:

```bash
curl -i http://localhost:8080/espacios
curl -i http://localhost:8080/clima
```

`/clima` necesita conexión a Open-Meteo. Para detener el servidor, usen Ctrl+C en la terminal donde se ejecuta. Revisen [CHALLENGE.md](CHALLENGE.md) para el reto completo.

# Challenge: reservas, clima y evidencia

## Propósito y punto de partida

Trabajen en equipo sobre una aplicación Java para reservar espacios y consultar el clima de Tuluá. Analicen el código, fortalezcan una regla, verifiquen el consumo de una API real, automaticen comprobaciones, creen una imagen Docker y documenten sus resultados. La observabilidad es una extensión opcional para explorar después de revisar el material recién publicado. No es necesario crear una base de datos ni una interfaz gráfica.

El proyecto **ya contiene** servidor, servicio, cliente HTTP y pruebas. El workflow de GitHub Actions debe ser creado por el equipo. El cliente consulta Open-Meteo sin clave, y la prueba inicial usa un servidor simulado local. Las reservas se guardan solo en memoria; el clima es informativo y **no** determina disponibilidad. **Faltan** la validación de cruces y el Dockerfile: ustedes deben implementarlos. La ruta `/health` y los registros son una extensión opcional. No eliminen ni deshabiliten pruebas para obtener un resultado exitoso.

## Organización de 180 minutos

| Tiempo | Trabajo |
|---|---|
| 10 min | Leer, crear copia y organizar equipo |
| 25 min | Explorar código y probar regla inicial |
| 35 min | Implementar y probar conflictos de reserva |
| 25 min | Analizar API de clima y error de servicio |
| 10 min | Pausa |
| 35 min | Construir imagen y ejecutar contenedor |
| 25 min | Git, Actions y evidencia |
| 15 min | Presentación y cierre |

Pueden consultar sus apuntes y videos. Al finalizar, entreguen evidencia real y declaren lo pendiente.

## 1. Preparación (10 min)

Creen un fork o una copia propia del repositorio, seleccionando la rama `challenge-reservas` como base, y clónenlo. No trabajen sobre la rama de la docente. En la raíz de su copia:

```bash
git status
git switch -c equipo/reservas
java -version
git rev-parse --short HEAD
```

Requieren Java 21, Git, Docker en ejecución y conexión para descargar dependencias y consultar el clima. En macOS/Linux, si hace falta: `chmod +x gradlew`. En Windows usen `gradlew.bat` en vez de `./gradlew`.

## 2. Analizar el sistema (25 min)

1. Lean `Reserva.java`, `ReservasService.java`, `ReservasApp.java`, `ClimaClient.java` y las pruebas. Dibujen: cliente HTTP → servidor → servicio de reservas o cliente de clima → Open-Meteo.
2. Ejecuten `./gradlew clean test` y abran `build/reports/tests/test/index.html`. Registren cuántas pruebas pasan. Inicialmente las pruebas existentes deben pasar, aunque aún no comprueban cruces.
3. Ejecuten `./gradlew classes` y luego `java -cp build/classes/java/main ReservasApp`. Mantengan esa terminal abierta y usen otra para:

```bash
curl -i http://localhost:8080/espacios
curl -i http://localhost:8080/clima
```

Identifiquen en el JSON `current.temperature_2m` y `current.precipitation`, sus unidades y hora. Estos valores varían; no esperen un número fijo. Describan cómo `ClimaClient` prepara la solicitud, espera la respuesta, revisa el estado y devuelve el cuerpo. Expliquen por qué su prueba local no necesita internet.

## 3. Regla de reservas (35 min)

**Problema:** hoy pueden registrarse dos reservas superpuestas del mismo espacio. Implementen la regla dentro de `ReservasService.reservar`: dos intervalos se cruzan cuando el inicio del primero es anterior al fin del segundo y el inicio del segundo es anterior al fin del primero. Si existe conflicto para el mismo espacio, rechacen la nueva reserva con `IllegalArgumentException`; el servidor ya transforma esa excepción en HTTP 400.

Agreguen al menos tres pruebas automáticas: conflicto parcial del mismo espacio, horarios consecutivos permitidos y mismo horario en espacios distintos permitido. Ejecuten de nuevo las pruebas. Los intervalos son `[inicio, fin)`: una reserva que empieza exactamente cuando termina otra **sí** se permite. No se exige comprobar fechas futuras en este ejercicio.

Prueben por HTTP en dos terminales, con el servidor reiniciado después de compilar los cambios. Por ejemplo, primero ejecuten `./gradlew classes` y reinicien `java -cp build/classes/java/main ReservasApp`:

```bash
curl -i -X POST 'http://localhost:8080/reservas?espacio=cancha-1&inicio=2026-12-05T10:00&fin=2026-12-05T11:00'
curl -i -X POST 'http://localhost:8080/reservas?espacio=cancha-1&inicio=2026-12-05T10:30&fin=2026-12-05T11:30'
curl -i http://localhost:8080/reservas
```

Esperado: primera respuesta 201 y segunda 400, con una única reserva registrada. Si repiten el primer comando sin reiniciar o limpiar los datos, puede ser rechazado como conflicto. Las fechas son ejemplos locales sin zona horaria; no se está reservando un espacio real.

## 4. Consumo de API y fallos (25 min)

Expliquen qué dirección, método, parámetros y datos usa `/clima`. ¿Qué ocurre si la API externa no responde o devuelve un código distinto de 200? Revisen el 503 en `ReservasApp` y agreguen una prueba del cliente que simule una respuesta no exitosa con un servidor local, sin depender de Open-Meteo. No modifiquen el clima para aceptar o rechazar reservas.

Si no hay internet, documenten que la consulta real no pudo comprobarse; continúen con la prueba simulada y expliquen la diferencia entre ambas evidencias. Sin dependencias de Gradle descargadas previamente, también se necesita internet para prepararlas.

## 5. Docker (35 min)

Creen un `Dockerfile` de varias etapas: Java 21 JDK para compilar y ejecutar las pruebas; Java 21 JRE para ejecutar `ReservasApp`. Copien las clases compiladas a la etapa final. El servidor ya escucha en `0.0.0.0` dentro del contenedor; publiquen el puerto solo en `127.0.0.1` del computador. Desde la raíz:

```bash
docker build -t reservas-reto:1.0 .
docker run -d --name reservas-reto -p 127.0.0.1:8082:8080 reservas-reto:1.0
docker ps --filter name=reservas-reto
curl -i http://127.0.0.1:8082/espacios
curl -i http://127.0.0.1:8082/clima
```

Si el puerto o nombre está ocupado, elijan otro y documenten. La imagen es el paquete construido; el contenedor es una instancia en ejecución. El puerto 8082 pertenece al computador y el 8080 a la aplicación dentro del contenedor. Los datos en memoria del contenedor son independientes de los de la ejecución local.

## 6. Observabilidad: extensión opcional

Si terminan las actividades principales y han revisado el material de observabilidad, pueden explorar lo siguiente; no es obligatorio para esta entrega. Añadan `GET /health` con respuesta 200 cuando el proceso atienda solicitudes y agreguen una prueba automatizada apropiada. Expliquen que ese 200 no garantiza que Open-Meteo funcione ni que todas las reglas sean correctas. Registren inicio y resultados de solicitudes aceptadas o rechazadas con información útil; no registren tokens ni datos personales innecesarios.

Reconstruyan la imagen para incluir sus cambios, reemplacen el contenedor del reto y consulten `/health`, una reserva válida y una inválida; revisen `docker logs reservas-reto`. Antes de eliminar el contenedor comprueben que corresponde a esta práctica: `docker rm -f reservas-reto`. Un 400 por datos inválidos o conflicto es un rechazo esperado, no una caída.

## 7. Git, Actions y entrega (40 min)

Creen `.github/workflows/ci.yml` con un flujo que se active con `push` y `pull_request`, prepare Java 21, ejecute `./gradlew clean test` y guarde `build/reports/tests/test/` como artefacto, incluso cuando haya fallos y el reporte exista. Apóyense en los videos y en la documentación de GitHub Actions; esta configuración no está resuelta en el repositorio. Publiquen la rama de su equipo y creen un Pull Request en su propia copia:

```bash
./gradlew clean test
git status
git add .
git commit -m 'Implementar challenge de reservas'
git push -u origin equipo/reservas
```

En **Actions** identifiquen el commit, pasos y resultado. Busquen el artefacto `reporte-pruebas`; si falta, investiguen y documenten, sin afirmar que existe. Actualicen su README con cómo compilar, ejecutar, consultar y verificar lo implementado, además de sus limitaciones.

Entreguen el enlace al repositorio o Pull Request, el commit y una ficha con: caso, entrada, esperado, observado, evidencia y siguiente paso. Incluyan al menos conflicto, caso consecutivo, consulta de clima, fallo simulado de API y Actions; incluyan salud y registros solamente si realizaron la extensión opcional. Identifiquen la ruta o enlace al reporte si está disponible. Cada integrante explica una parte; si no completan algo, registren lo logrado y cómo continuarían.

## Para el proyecto final

Relacionen una regla y su prueba, el consumo de una fuente de datos, la ejecución en contenedor y, si exploraron observabilidad, una señal para diagnosticar fallos. Este reto no implementa persistencia ni sustituye los requisitos del proyecto final.

## Fuentes

- [Open-Meteo: API de pronóstico](https://open-meteo.com/en/docs)
- [Java HttpClient](https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpClient.html)
- [Docker: imágenes y contenedores](https://docs.docker.com/get-started/docker-concepts/the-basics/)
- [GitHub Actions](https://docs.github.com/en/actions)

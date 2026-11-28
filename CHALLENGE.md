# Challenge: Centro de control de misiones

## Misión y punto de partida

El centro de control debe decidir si la carga de una misión cabe en su nave. Además puede consultar una galería de imágenes espaciales usando la API pública de NASA. La galería es informativa: no afecta la regla de capacidad.

El proyecto incluye clases Java, una aplicación de consola, un cliente HTTP y dos pruebas iniciales. **Faltan la regla de capacidad, sus pruebas, el workflow y el Dockerfile**: ustedes deben implementarlos. La observabilidad es opcional. El proyecto compila y las pruebas existentes pasan, pero eso no significa que la regla pendiente esté implementada.

## Plan de 180 minutos

| Tiempo | Actividad |
|---|---|
| 15 min | Organizar equipo, copiar repositorio y explorar archivos |
| 35 min | Implementar regla de capacidad |
| 30 min | Agregar y ejecutar pruebas |
| 10 min | Pausa |
| 30 min | Crear workflow y revisar Actions |
| 30 min | Crear imagen y ejecutar con Docker |
| 15 min | Consultar API y preparar evidencias |
| 15 min | Presentar y cerrar |

## 1. Preparación

Creen una copia o fork del repositorio asignado, clónenlo y creen una rama de trabajo; no editen directamente el repositorio de la docente. Necesitan Java 21, Git, Docker y acceso a internet para la primera descarga de dependencias y la consulta real a NASA. En macOS/Linux:

```bash
git status
git switch -c equipo/mision
java -version
chmod +x gradlew
./gradlew clean test
./gradlew classes
java -cp build/classes/java/main CentroControl Aurora 1000 400 600
```

En Windows cambien `./gradlew` por `gradlew.bat`; no ejecuten `chmod`. Inicialmente la última instrucción indica que la regla está pendiente: es el comportamiento previsto. La prueba inicial solo comprueba que `Mision` protege su lista de cargas; la prueba de galería usa un servidor local simulado.

## 2. Regla de negocio

En `EvaluadorMision.puedeDespegar`, implementen la validación y la decisión:

- La capacidad debe ser mayor que cero y los pesos no pueden ser negativos. Para datos inválidos lancen `IllegalArgumentException` con un mensaje claro.
- La suma de los pesos debe ser menor o igual a la capacidad para aceptar. Si la supera, devuelvan `false`.
- Una carga vacía se acepta con peso total cero si la capacidad es positiva. Usen una suma que no se desborde con varios valores enteros grandes.

Ejemplo: capacidad 1000 kg con cargas 400 y 600 se acepta; con 400 y 601 se rechaza. Tras implementar, ejecuten `./gradlew classes` y:

```bash
java -cp build/classes/java/main CentroControl Aurora 1000 400 600
java -cp build/classes/java/main CentroControl Aurora 1000 400 601
java -cp build/classes/java/main CentroControl Aurora 1000 -1
```

Esperen respectivamente `APROBADA`, `RECHAZADA` y un mensaje de datos inválidos. Las misiones son ficticias.

## 3. Pruebas automatizadas

Agreguen pruebas de capacidad exacta, carga superior e inferior al límite, peso negativo, capacidad inválida, lista vacía y suma de pesos grandes. Definan entrada, resultado esperado y riesgo que cubre cada prueba. Ejecuten `./gradlew clean test` y abran `build/reports/tests/test/index.html`. No eliminen ni deshabiliten pruebas para obtener verde.

## 4. Git y GitHub Actions

Creen `.github/workflows/ci.yml` para eventos `push` y `pull_request`, Java 21, ejecución de `./gradlew clean test` y publicación del reporte de pruebas como artefacto cuando se haya generado, incluso ante fallos. La automatización no está incluida: es parte del reto. Publiquen sus cambios en la rama de su equipo:

```bash
git status
git add .
git commit -m 'Implementar reglas de mision'
git push -u origin equipo/mision
```

Creen un Pull Request en su propia copia. En Actions identifiquen el commit, los pasos y el resultado; busquen el reporte y documenten si no se generó. No supongan que existe.

## 5. Docker

Creen un `Dockerfile` con dos etapas: JDK 21 para compilar y ejecutar pruebas; JRE 21 para ejecutar `CentroControl`. Copien las clases compiladas. Propongan un `ENTRYPOINT` que permita pasar argumentos al programa. Desde la raíz:

```bash
docker build -t centro-misiones:1.0 .
docker run --rm centro-misiones:1.0 Aurora 1000 400 600
docker run --rm centro-misiones:1.0 Aurora 1000 400 601
```

Esperen `APROBADA` y `RECHAZADA`. `--rm` elimina cada contenedor terminado, no la imagen. Expliquen qué representa la imagen, qué es un contenedor y por qué deben volver a construir la imagen después de cambiar el código.

**Para explorar más:** el [README](README.md#quieren-ejecutar-la-imagen-de-un-compañero-en-otro-computador) explica de manera opcional cómo compartir la imagen con otro computador mediante un archivo o Docker Hub.

## 6. Exploren la API

El [README](README.md#qué-aporta-la-api-de-la-nasa-y-cómo-la-consultamos) explica la dirección, la estructura del JSON, qué muestra el programa y la diferencia entre consulta real y prueba simulada.

Ejecuten `java -cp build/classes/java/main CentroControl --galeria` y revisen el JSON. Identifiquen en `GaleriaNasa` la dirección, método HTTP, tiempo de espera y comprobación del código de respuesta. Expliquen por qué la prueba usa un servidor local y qué ocurre si la API no responde. Si no hay internet, registren que la consulta real no se comprobó y ejecuten la prueba simulada; no confundan ambas evidencias.

## 7. Entrega y demostración

Entreguen enlace al repositorio o Pull Request, identificador del commit, README con pasos de ejecución y una ficha con caso, entrada, esperado, observado y evidencia. Incluyan regla, pruebas, resultado de Actions, ejecución en Docker y consulta de API o motivo por el que no pudo hacerse. Cada integrante debe explicar una parte. Si algo queda incompleto, describan qué funciona y el siguiente paso.

## Extensión opcional: observabilidad

Si ya revisaron el material reciente y terminaron el reto, pueden añadir registros útiles para el inicio y la decisión de una misión. No escriban datos personales innecesarios. Esta extensión no es obligatoria.

## Fuentes

- [NASA Image and Video Library API](https://images.nasa.gov/docs/images.nasa.gov_api_docs.pdf)
- [GitHub Actions](https://docs.github.com/en/actions)
- [Docker: imágenes y contenedores](https://docs.docker.com/get-started/docker-concepts/the-basics/)
- [Gradle: pruebas Java](https://docs.gradle.org/current/userguide/java_testing.html)
- [JUnit 5](https://junit.org/junit5/docs/current/user-guide/)

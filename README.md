# Challenge: Centro de control de misiones

Proyecto base en Java 21 para el challenge de Desarrollo de Software II. Lean [CHALLENGE.md](CHALLENGE.md) antes de comenzar.

El proyecto contiene `Mision`, una consola `CentroControl`, `EvaluadorMision`, un cliente HTTP `GaleriaNasa` y dos pruebas iniciales. La regla de capacidad **está pendiente**: al intentar evaluar una misión, el programa informa que deben implementarla. No hay Dockerfile ni workflow; son parte del reto. Observabilidad es opcional.

## Preparación

Se necesita Java 21 y, para la primera descarga de Gradle y dependencias, acceso a internet. Desde la raíz:

```bash
chmod +x gradlew
./gradlew clean test
./gradlew classes
java -cp build/classes/java/main CentroControl --galeria
java -cp build/classes/java/main CentroControl Aurora 1000 400 600
```

En Windows usen `gradlew.bat` en lugar de `./gradlew` y no necesitan `chmod`. La galería consulta la API pública de imágenes NASA y devuelve JSON; necesita conexión. La ejecución de Aurora inicialmente indica que la regla está pendiente. La galería es informativa y no determina si la misión puede despegar. Las pruebas existentes no prueban todavía la regla de capacidad.

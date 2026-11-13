# Práctica formativa: automatizamos las pruebas

**Asignatura:** Desarrollo de Software II  
**Modalidad:** parejas  
**Valoración:** actividad de práctica, sin calificación

## ¿Qué hace este proyecto?

Es un programa pequeño en Java que calcula el precio de una compra:

- Si la persona es socia, recibe un descuento del 10 %.
- Si no es socia, paga el precio completo.

Por ejemplo, para un precio de 10.000, una persona socia paga 9.000 y una
persona que no es socia paga 10.000.

El proyecto incluye una prueba con JUnit para el primer caso. El código y la
prueba son el punto de partida: durante la actividad crearán las
automatizaciones usando GitHub Actions y consultando la documentación.

## Archivos principales

- **src/main/java/PriceCalculator.java:** contiene el cálculo.
- **src/test/java/PriceCalculatorTest.java:** contiene una prueba inicial.
- **build.gradle.kts:** configura Java, Gradle y JUnit.
- **gradlew, gradlew.bat y gradle/wrapper/:** permiten usar Gradle Wrapper.

El repositorio no contiene workflows resueltos. Su equipo los creará.

## Antes de comenzar

1. Obtengan una copia del proyecto donde puedan publicar cambios. La docente
   les indicará si trabajarán mediante un fork o en un repositorio asignado.
2. Revisen el código y expliquen qué debería pasar en cada uno de los ejemplos.
3. Si es posible, ejecuten las pruebas localmente con Java 21:

   - macOS o Linux: **./gradlew test**
   - Windows: **gradlew.bat test**

El Wrapper descarga Gradle la primera vez si no está disponible; Gradle también
necesita acceso a las dependencias del proyecto. El archivo gradlew debe
conservar su permiso de ejecución en Linux.

## Reto 1: pruebas al publicar

Creen un workflow para que, al hacer push, GitHub:

1. Obtenga el código del repositorio.
2. Prepare una versión de Java compatible con el proyecto.
3. Construya el proyecto y ejecute las pruebas con Gradle Wrapper.

Registren y publiquen el cambio. Luego entren a **Actions**, abran la ejecución
y localicen cada paso. Expliquen qué ocurrió y qué prueba se ejecutó.

Como siguiente paso, agreguen una prueba para el caso de una persona que no
es socia. Publíquenla y comprueben que el flujo vuelve a ejecutarse.

## Reto 2: conservar evidencia

Investiguen cómo guardar el reporte de pruebas como **artefacto** de una
ejecución. La intención es poder descargarlo para revisarlo después.

Piensen:

- ¿Dónde genera Gradle el reporte?
- ¿Qué ocurre si una prueba falla?
- Si el reporte no llegó a generarse, ¿qué debería mostrar el flujo?

Pueden ampliar el primer workflow. Comprueben el resultado en la ejecución
correspondiente, sin ocultar el fallo de una prueba.

## Reto 3: ejecución manual

Investiguen cómo permitir que un workflow se inicie manualmente desde GitHub.
La ejecución puede construir el mismo proyecto y ejecutar las pruebas.

Revisen la documentación sobre **workflow_dispatch** y observen dónde aparece
la opción para iniciar la ejecución. GitHub requiere que el archivo del
workflow esté en la rama predeterminada para poder iniciarlo manualmente.
Si trabajan en una copia, revisen con la docente cómo incorporar allí el archivo.

## ¿Cómo comprobamos lo que hicimos?

Al terminar, estén preparados para mostrar:

- El archivo o archivos de workflow que crearon.
- Una ejecución iniciada por push y su resultado.
- La prueba adicional y el resultado esperado para una persona no socia.
- Si completaron los otros retos, el artefacto y una ejecución manual.
- Una dificultad encontrada y cómo la investigaron.

La actividad es formativa. Empiecen por el reto 1; la docente les indicará
cuánto tiempo dedicar a los demás retos.

## Documentación para consultar

- [Conceptos de GitHub Actions](https://docs.github.com/es/actions/get-started/understand-github-actions).
- [Creación y prueba de Java con Gradle](https://docs.github.com/es/actions/tutorials/build-and-test-code/java-with-gradle).
- [Eventos que desencadenan workflows](https://docs.github.com/es/actions/reference/workflows-and-actions/events-that-trigger-workflows).
- [Almacenar datos como artefactos](https://docs.github.com/es/actions/how-tos/writing-workflows/choosing-what-your-workflow-does/storing-and-sharing-data-from-a-workflow).
- [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html).

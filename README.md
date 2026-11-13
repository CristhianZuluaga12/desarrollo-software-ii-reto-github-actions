# Actividad formativa: automatizamos pruebas con GitHub Actions

**Asignatura:** Desarrollo de Software II  
**Modalidad:** parejas · **Valoración:** sin calificación

## ¿Qué hace este proyecto?

El programa calcula el precio de una compra. Una persona socia obtiene un
descuento del 10 %; quien no es socio paga el precio completo. Para un precio
de 10.000 se esperan 9.000 con descuento y 10.000 sin descuento.

El proyecto incluye una prueba inicial con JUnit. Su reto es crear y explorar
automatizaciones de GitHub Actions consultando la documentación. Los
workflows no están resueltos en este repositorio.

## Archivos que van a utilizar

- `src/main/java/PriceCalculator.java`: cálculo del precio.
- `src/test/java/PriceCalculatorTest.java`: prueba del descuento para socios.
- `build.gradle.kts`: configuración de Java y JUnit.
- `gradlew`, `gradlew.bat` y `gradle/wrapper/`: Gradle Wrapper.
- `.github/`: carpeta en la que podrán crear `workflows/`.

## 1. Preparar una copia y proteger main

1. Trabajen en una copia o repositorio asignado donde tengan permiso para
   publicar. La docente les indicará cómo obtenerla. No hagan cambios directos
   en el repositorio base de la clase.
2. En su copia, creen una rama con un nombre que identifique al equipo, por
   ejemplo `actividad/nombre-apellido`. Hagan allí todos los cambios.
3. En el repositorio de su copia, investiguen cómo crear una regla de protección
   para `main`. La regla debe **exigir un Pull Request antes de integrar** y
   mantener desactivados los cambios forzados y la eliminación de esa rama.
   Si son administradores, revisen también si pueden desactivar la posibilidad
   de saltarse la regla.
4. Abran el Pull Request desde su rama hacia `main` cuando estén listos para
   mostrar el trabajo. **Déjenlo abierto; no hagan merge durante la práctica.**

Para crear una rama desde su copia local:

```bash
git switch -c actividad/nombre-apellido
```

**Si no tienen permisos de administración o la protección no está disponible:**
avisen a la docente y trabajen con el acuerdo de no hacer push ni merge
directamente a `main`. La disponibilidad de estas reglas depende del plan y
de la visibilidad del repositorio; no necesitan pagar por esta actividad.
Revisen [cómo administrar una regla de protección](https://docs.github.com/es/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/managing-a-branch-protection-rule).

## 2. Identificar a quienes trabajan

Configuren en **su copia local del repositorio** el nombre y correo que desean
asociar a sus futuros commits. Cada integrante que cree commits desde su
computador debe configurar su propia identidad:

```bash
git config --local user.name "Nombre Apellido"
git config --local user.email "correo-asociado-a-github"
```

Reemplacen los datos por los propios. Pueden usar su dirección privada
`noreply` de GitHub. El correo de un commit puede quedar visible para quienes
tengan acceso al repositorio. Para comprobar la autoría del último commit:

```bash
git log -1 --format="%an <%ae>"
```

La **autoría del commit** y `github.actor` son datos distintos:
`github.actor` identifica la cuenta de GitHub asociada a la ejecución; no se
puede cambiar escribiendo otro nombre o correo en el workflow. Investiguen
cómo mostrar ese usuario automáticamente en el registro de la ejecución y,
en una ejecución por `push`, cómo consultar el autor del último commit.

Documentación: [nombre en Git](https://docs.github.com/es/get-started/git-basics/setting-your-username-in-git),
[correo para commits](https://docs.github.com/es/account-and-profile/how-tos/email-preferences/setting-your-commit-email-address)
y [contextos de GitHub Actions](https://docs.github.com/es/actions/reference/workflows-and-actions/contexts).

## 3. Revisar el proyecto antes de automatizar

Lean el cálculo y la prueba. ¿Qué resultado esperan para una persona socia?
¿Qué resultado deberían comprobar para alguien que no es socio?

Si cuentan con Java 21 y acceso a las dependencias de Gradle, pueden ejecutar:

```bash
# macOS o Linux
./gradlew test
```

En Windows: `gradlew.bat test`. El Wrapper descarga Gradle si es necesario.
El archivo `gradlew` debe conservar su permiso de ejecución en Linux.

## Reto 1: pruebas cada vez que publiquen

En su rama, creen `.github/workflows/ci.yml` para que GitHub ejecute el flujo
en los eventos `push` y `pull_request` hacia `main`:

1. Obtengan el código del repositorio.
2. Preparen Java 21 en un runner de Ubuntu.
3. Ejecuten `./gradlew clean build` y comprueben el resultado.
4. Muestren en el registro el usuario de GitHub que inició la ejecución.
   Para la ejecución por `push`, investiguen cómo consultar el nombre y el
   correo asociados al último commit que ustedes realizaron.

**Pistas documentadas:** [actions/checkout](https://github.com/actions/checkout),
[actions/setup-java](https://github.com/actions/setup-java),
[contexto github](https://docs.github.com/es/actions/reference/workflows-and-actions/contexts)
y [eventos](https://docs.github.com/es/actions/reference/workflows-and-actions/events-that-trigger-workflows).
Consulten sus instrucciones para elegir versiones y parámetros compatibles.
Para mostrar datos del contexto, consulten cómo pasarlos como variables de
entorno a un paso `run`.

Publiquen el cambio en su rama y abran **Actions**. Identifiquen el evento,
el usuario que inició la ejecución, el resultado de cada paso y la prueba.
Si un `push` a una rama con un PR abierto activa ambos eventos, podrían
aparecer dos ejecuciones: revisen cuál corresponde a cada evento.

## Reto 2: agreguen una prueba y conserven su reporte

1. Agreguen una prueba para una compra de 10.000 sin descuento. ¿Cuál es el
   resultado esperado? Publíquenla y localicen la nueva ejecución.
2. Investiguen cómo guardar el reporte de Gradle como **artefacto**, incluso
   si una prueba falla y el reporte llegó a generarse.
3. Descarguen y abran el reporte. No oculten ni ignoren fallos para obtener
   un resultado verde.

Pistas: [actions/upload-artifact](https://github.com/actions/upload-artifact)
y [cómo compartir datos mediante artefactos](https://docs.github.com/es/actions/how-tos/writing-workflows/choosing-what-your-workflow-does/storing-and-sharing-data-from-a-workflow).
Si el reporte no existe porque las pruebas no llegaron a ejecutarse, expliquen
cómo lo identificarían.

## Reto 3: ejecución manual

Investiguen el evento `workflow_dispatch` y permitan ejecutar manualmente
un workflow que construya y pruebe el proyecto. Revisen dónde aparece el
botón para iniciarlo y qué información ofrece su ejecución.

Para que GitHub muestre el botón, el archivo debe existir en la rama
predeterminada de **su copia**. Como `main` está protegida, hablen con la
docente antes de integrar ese archivo mediante un PR revisado. Si no pueden
hacerlo durante la práctica, expliquen el procedimiento y déjenlo pendiente.

## Socialización

Muestren su rama y su PR abierto, el archivo o archivos de workflow, una
ejecución por `push`, la prueba nueva y una dificultad que investigaron. Si
alcanzan los retos 2 y 3, muestren también el reporte y la ejecución manual.

La actividad es formativa y **no tiene calificación**. No es necesario
terminar todos los retos en clase. Cada integrante debe poder explicar una
parte del trabajo.

## Documentación para seguir explorando

- [Conceptos de GitHub Actions](https://docs.github.com/es/actions/get-started/understand-github-actions).
- [Java con Gradle en GitHub Actions](https://docs.github.com/es/actions/tutorials/build-and-test-code/java-with-gradle).
- [Eventos que desencadenan workflows](https://docs.github.com/es/actions/reference/workflows-and-actions/events-that-trigger-workflows).
- [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html).

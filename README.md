# Sistema de Gestión de Hábitos y Sueño

Proyecto de Programación II desarrollado en Java para IntelliJ IDEA.

## Contenido

- Catálogo de hábitos alimenticios, de estudio, de higiene y recreativos.
- Metas SMART, metas de hábitos y de sueño, planificación y cronograma semanal.
- Rutinas de sueño y registros de sueño y cumplimiento.
- Menú de consola para crear, consultar, editar, eliminar y listar usuarios, hábitos, rutinas, metas, registros y catálogos.
- Dieciocho clases de pruebas con JUnit Jupiter 5.10.2 y una fábrica de datos de prueba.

Los paquetes del proyecto están bajo `ec.edu.uce.sghs`. El sistema incluye un usuario administrador de demostración.

## Abrir y ejecutar en IntelliJ IDEA

1. Clonar o descargar este repositorio.
2. Abrir el archivo `pom.xml` como proyecto Maven.
3. Configurar el SDK del proyecto y de Maven con JDK 27, según la versión declarada en `pom.xml`.
4. Recargar el proyecto Maven para resolver la dependencia de JUnit.
5. Ejecutar la clase `ec.edu.uce.sghs.Main` para iniciar el sistema. La opción `0` permite volver o salir.
6. Para ejecutar las pruebas, seleccionar `src/test/java` y usar la opción de ejecutar todas las pruebas en IntelliJ. También se pueden ejecutar con `mvn test`; el proyecto configura Maven Surefire 3.2.5.

## Archivos del proyecto

- `src/main/java/ec/edu/uce/sghs`: código fuente y clase de inicio.
- `src/test/java/ec/edu/uce/sghs/test`: pruebas JUnit y datos de prueba.
- `pom.xml`: configuración Maven.

Los archivos compilados (`target/`) y la configuración local del editor (`.idea/`) se excluyen del repositorio.

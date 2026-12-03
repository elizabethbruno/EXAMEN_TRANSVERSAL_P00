# EXAMEN_TRANSVERSAL_P00
## Descripción del proyecto

AudioNorte es un estudio de producción sonora que actualmente utiliza planilla para registrar
sus solicitudes, lo que genera problemas en los registros, cobros y seguimiento de los servicios.

El objetivo del proyecto es desarrollar una aplicación de escritorio que permita gestionar las solicitudes
de grabación y mezcla, calcular sus costos y administrar la información de los artistas.

## Tecnologías que utilizaremos:

- Java 21
- JavaFX
- MySQL
- SceneBuilder
- Maven
- GitHub
- Intellij IDEA

## Variantes asignadas

- **R1:** Avance secuencial de estados: Pendiente, En proceso y Finalizada.
Las solicitudes finalizadas no podran ser editadas ni eliminadas.

- **I4:** Mostrar la cantidad de solicitudes y la suma de sus valores, actualizando ambos datos despues de cada operación.

## Configuracion y ejecucion del proyecto

Requisitos

- Java 21.
- Maven.
- MySQL
- Intellij IDEA

Configuracio´n de la base de datos

1. Ejecutar el archivo audionorte.sql desde MySQL Workbench.
2. Crear el usuario usuario_audio con permisos SELECT,INSERT,UPDATE y DELETE sobre audionorte.
3. Verificar que MySQL esté utilizando el puerto 3306.

Configuración de la contraseña
1. En Intellij ingresar a Run -> Edit Configurations.
2. Crear una configuracion Application para com.example.audionorte.Launcher.
3. En Environment variables agregar AUDIO_PASSWORD con la contraseña local de usuario MySQL.
4. Presionar Apply y OK.
5. Ejecutar Launcher.

Por seguridad, la contraseña de MySQL no se almacena en el código
fuente ni se publica en GitHub.

# CafeRuta

Aplicación Android hecha en Kotlin para ver, filtrar y gestionar cafeterías según su categoría.

## Versión 1.3

En esta versión se ha añadido el sistema de usuarios con Firebase y el guardado de sesión:

- **Registro de usuarios:** Al pulsar en registrarse se abre una ventana para introducir el correo y la contraseña. Firebase envía un correo de verificación y hasta que no se confirma no deja entrar en la aplicación.
- **Inicio de sesión:** Comprueba en Firebase que el usuario exista, que la contraseña sea correcta y que el correo esté verificado.
- **Guardar sesión (SharedPreferences):** Al iniciar sesión correctamente, se guarda el estado del usuario para que al cerrar la app y volver a abrirla entre directamente sin pedir otra vez el login.
- **Cerrar sesión:** En la barra superior (`Toolbar`) se ha añadido un botón para cerrar la sesión en Firebase, borrar las preferencias guardadas y volver a la pantalla de login.
- **Recuperar contraseña:** Permite escribir el correo y solicitar un enlace de Firebase para cambiar la contraseña.
## Requisitos

- Archivo `google-services.json` colocado dentro de la carpeta `app/`.
- Método de inicio de sesión con **Correo electrónico/contraseña** activado en Firebase Authentication.
# CafeRuta

Aplicación Android hecha en Kotlin para ver, filtrar y gestionar cafeterías según su categoría.

## Novedades de la Versión 1.3

En esta versión he añadido el registro e inicio de sesión con Firebase y el guardado de sesión, además de los cambios que faltaban de la versión 1.2:

- **Registro de usuarios:** Al pulsar en registrarse se abre una ventana para escribir el correo y la contraseña. Firebase envía un correo de verificación y hasta que no se confirma no deja entrar en la aplicación.
- **Inicio de sesión:** Comprueba en Firebase que el usuario exista, que la contraseña sea correcta y que el correo esté verificado.
- **Guardar sesión:** Al iniciar sesión correctamente se guarda el usuario con SharedPreferences para que, al cerrar la app y volver a abrirla, entre directamente sin pedir otra vez el login.
- **Cerrar sesión:** En la barra superior hay un menú de opciones para cerrar la sesión en Firebase, borrar las preferencias guardadas y volver al login.
- **Recuperar contraseña:** Permite escribir el correo y pedir un enlace de Firebase para cambiar la contraseña.
- **Navegación y detalle:** He añadido Navigation Component con su grafo de navegación y una pantalla para ver los detalles al pulsar encima de una cafetería.
- **Carpetas ordenadas:** He reorganizado las clases en paquetes para separar activities, fragments, adapters, dialogs, models y data.

## Requisitos

- Tener el archivo google-services.json dentro de la carpeta app.
- Tener activado el inicio de sesión con correo electrónico y contraseña en Firebase Authentication.
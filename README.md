# CafeRuta ☕

Aplicación Android desarrollada en Kotlin para descubrir, filtrar y gestionar cafeterías con encanto organizadas por categorías.

---

## Características principales

- **Autenticación con Firebase (`FirebaseAuth`):**
  - Registro de nuevos usuarios mediante ventana modal (`DialogRegistro`) con validación de campos y envío automático de correo de verificación.
  - Inicio de sesión (`LoginActivity`) restringido únicamente a cuentas con correo electrónico verificado.
  - Recuperación y restablecimiento de contraseña mediante envío de enlace por correo electrónico.
- **Persistencia de sesión (`SharedPreferences`):**
  - Al iniciar sesión correctamente, el estado y el correo del usuario se almacenan en preferencias compartidas (`preferencias_caferuta`) para acceder directamente a la pantalla principal al reabrir la aplicación.
- **Barra de herramientas y cierre de sesión (`Toolbar`):**
  - Menú de opciones (`toolbar_menu.xml`) integrado en `MainActivity` para cerrar la sesión en Firebase, limpiar `SharedPreferences` y regresar a `LoginActivity`.
- **Catálogo y filtrado por categorías:**
  - Listado dinámico de cafeterías (`CafeteriasFragment`) con filtro horizontal interactivo por categorías (`CategoriasFragment`).
  - Creación, edición y eliminación de cafeterías mediante cuadros de diálogo (`DialogNewCafeteria`, `DialogEditCafeteria`, `DialogDeleteCafeteria`).

---

## Historial de versiones

### Versión 1.3 (Actual) — Autenticación Firebase y Persistencia
- Integración del SDK de **Firebase Authentication** (`firebase-auth`) y configuración de `google-services.json`.
- Implementación del flujo completo de registro con verificación de correo electrónico en `DialogRegistro.kt`.
- Validación de usuario verificado y recuperación de contraseña en `LoginActivity.kt`.
- Persistencia de sesión mediante `SharedPreferences` para omitir el inicio de sesión si ya existe una sesión activa.
- Incorporación de `Toolbar` con `toolbar_menu.xml` en `MainActivity.kt` para mostrar el usuario activo y gestionar el cierre de sesión.

### Versión 1.2 — Fragmentos y Filtrado
- Estructuración de la interfaz principal mediante `CategoriasFragment` y `CafeteriasFragment`.
- Implementación del filtrado horizontal por categorías y operaciones CRUD sobre cafeterías.

---

## Estructura del proyecto

```text
app/src/main/java/com/example/versin12/
├── adapter/
│   ├── AdapterCafeteria.kt
│   ├── AdapterCategoria.kt
│   ├── ViewHCafeteria.kt
│   └── ViewHCategoria.kt
├── dialogues/
│   ├── DialogDeleteCafeteria.kt
│   ├── DialogEditCafeteria.kt
│   ├── DialogNewCafeteria.kt
│   └── DialogRegistro.kt
├── fragment/
│   ├── CafeteriasFragment.kt
│   └── CategoriasFragment.kt
├── models/
│   ├── ArgumentsCafeteria.kt
│   ├── Cafeteria.kt
│   └── Categoria.kt
├── objects_models/
│   └── Repository.kt
├── LoginActivity.kt
└── MainActivity.kt
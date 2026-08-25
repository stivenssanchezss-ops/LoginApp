# LoginApp — Módulo de Login e Inicio de Sesión (Kotlin)

Proyecto de ejemplo con **2 Activities** que demuestra:
- Layouts (`ConstraintLayout`) y Widgets (`EditText`, `Button`, `TextView`)
- Lógica en Kotlin (`OnClickListener`, validación de campos)
- Comunicación entre pantallas con **Intent explícito** y **putExtra / getStringExtra**

## Cómo abrir el proyecto
1. Abre **Android Studio**.
2. `File > Open...` y selecciona la carpeta `LoginApp`.
3. Espera a que Gradle sincronice (puede tardar unos minutos la primera vez).
4. Ejecuta la app en un emulador o dispositivo físico (▶ Run).

## Estructura del proyecto
```
LoginApp/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/loginapp/
│       │   ├── LoginActivity.kt      -> Pantalla 1: login
│       │   └── WelcomeActivity.kt    -> Pantalla 2: bienvenida
│       └── res/
│           ├── layout/
│           │   ├── activity_login.xml
│           │   └── activity_welcome.xml
│           └── values/
│               ├── strings.xml
│               ├── colors.xml
│               └── themes.xml
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## Flujo de la app
1. **LoginActivity**: el usuario escribe su nombre de usuario y contraseña.
   - Si algún campo está vacío, se muestra un mensaje de error y no navega.
   - Si ambos campos tienen texto, se crea un `Intent` explícito hacia `WelcomeActivity` y se envía el usuario con `intent.putExtra("EXTRA_USUARIO", usuario)`.
2. **WelcomeActivity**: recupera el dato con `intent.getStringExtra("EXTRA_USUARIO")` y muestra `"¡Bienvenido/a, [Nombre]!"`.
   - Al presionar **"Cerrar Sesión"**, se llama a `finish()`, cerrando esta Activity y regresando automáticamente a `LoginActivity` (que permanece en la pila de navegación).

## Notas técnicas
- **No se usa Firebase ni backend real**: es una simulación puramente local, ideal para practicar Layouts, Widgets e Intents.
- La contraseña no se valida contra ningún usuario registrado; solo se comprueba que el campo no esté vacío (cumple el requerimiento del enunciado).
- `minSdk 21`, `targetSdk/compileSdk 34`, escrito 100% en Kotlin.

## Posibles extensiones (opcional)
- Guardar la contraseña con `inputType="textPassword"` ya está implementado.
- Agregar `SharedPreferences` para simular sesión persistente.
- Agregar una pantalla de "Registro" previa al login.

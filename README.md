# HuariqueHub Mobile

Aplicación móvil desarrollada en Kotlin con Android Studio y Jetpack Compose.

## Requisitos

- Android Studio
- JDK 17
- Emulador Android o dispositivo físico
- Conexión a internet

## Cómo ejecutar el proyecto

1. Abrir Android Studio.
2. Seleccionar la carpeta principal del proyecto: `HuariqueHub-App`.
3. Esperar a que termine la sincronización de Gradle.
4. Seleccionar un emulador Android.
5. Ejecutar la app con el botón Run.

## Tecnologías usadas

- Kotlin
- Jetpack Compose
- Retrofit
- Moshi
- OkHttp
- Coil
- osmdroid

## Funcionalidades principales

- Inicio de sesión
- Registro de usuario propietario
- Listado de huariques
- Búsqueda y filtros
- Favoritos
- Perfil de usuario
- Gestión de huariques y promociones

## Notas de desarrollo

La aplicación móvil consume los servicios del backend mediante Retrofit.

Para probar cambios visuales o validaciones simples, se recomienda ejecutar la app en un emulador Android desde Android Studio.

Antes de subir cambios, verificar que el proyecto compile correctamente y que la pantalla de inicio cargue sin errores.

## Mejoras implementadas – To-Be (TF)

- Actualización de la URL del backend desplegado en Railway.
- Validación del precio promedio de los huariques.
- Validación del formato de números telefónicos.
- Validación de horarios de apertura y cierre.
- Verificación de al menos un servicio disponible.
- Centralización de las reglas mediante HuariqueValidator.
- Protección contra solicitudes repetidas durante el guardado.
- Exclusión de registros de errores de la JVM mediante .gitignore.

## Pruebas unitarias

Se implementaron 12 pruebas unitarias con JUnit para verificar las reglas de validación del formulario de creación y edición de huariques.

Resultados obtenidos:

- Pruebas totales: 13.
- Pruebas nuevas: 12.
- Fallos: 0.
- Pruebas omitidas: 0.
- Tasa de éxito: 100%.

### Ejecución de pruebas

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

El reporte generado se encuentra en:

`app/build/reports/tests/testDebugUnitTest/index.html`
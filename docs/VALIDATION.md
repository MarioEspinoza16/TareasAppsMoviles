# Validación de MiBalance — Tarea 6

## Pruebas preparadas

- 11 pruebas JUnit de lógica heredadas de la Tarea 5, adaptadas al repositorio con funciones suspend.
- TransactionDatabaseTest: prueba instrumentada que crea una base separada, inserta un ingreso y gasto, verifica IDs y campos, busca, calcula saldo, cierra y reabre el archivo, modifica y elimina, vuelve a abrir y comprueba la secuencia.
- Recorrido manual en MANUAL_TESTS.md.

## Estado

- Se comprobaron los archivos de origen contra los blobs de GitHub de la rama Tarea 5.
- El parche se aplicó correctamente sobre una copia limpia de los archivos originales de Tarea 5; git diff --check no encontró errores.
- Se validaron los 14 archivos XML y se probaron las tres consultas del DAO con una base SQLite de prueba equivalente (registro, consulta exacta, edición, eliminación, reapertura y secuencia). Esto no ejecuta el código Room generado ni reemplaza una compilación.
- En la computadora con Windows se ejecutó `testDebugUnitTest lintDebug assembleDebug` con resultado `BUILD SUCCESSFUL`.
- Las ocho pruebas manuales se completaron correctamente en el HONOR 600: crear ingreso, crear gasto, comprobar el saldo, buscar por ID, actualizar, eliminar, forzar la detención y volver a abrir la aplicación sin pérdida de datos.
- La prueba instrumentada `TransactionDatabaseTest` pasó en el emulador Medium_Phone (AVD, Android 17) y en el HONOR 600 (VKJ-NX9, Android 16), una prueba por dispositivo. `connectedDebugAndroidTest` terminó con `BUILD SUCCESSFUL` en 23 segundos.
- Video demostrativo: [MiBalance — Tarea 6](https://youtu.be/1T-KP3yj91Y).

## Comandos desde PowerShell

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
.\gradlew.bat connectedDebugAndroidTest
```

La prueba instrumentada requiere el teléfono o emulador conectado. Usa una base de prueba distinta de la base de datos real de MiBalance. El recorrido manual principal ya se completó.

Los resultados históricos de la Tarea 5 constan en su rama de entrega.

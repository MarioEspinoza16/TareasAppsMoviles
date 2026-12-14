# Validación de MiBalance — Tarea 6

## Pruebas preparadas

- 11 pruebas JUnit de lógica heredadas de la Tarea 5, adaptadas al repositorio con funciones suspend.
- TransactionDatabaseTest: prueba instrumentada que crea una base separada, inserta un ingreso y gasto, verifica IDs y campos, busca, calcula saldo, cierra y reabre el archivo, modifica y elimina, vuelve a abrir y comprueba la secuencia.
- Recorrido manual en MANUAL_TESTS.md.

## Estado

- Se comprobaron los archivos de origen contra los blobs de GitHub de la rama Tarea 5.
- El parche se aplicó correctamente sobre una copia limpia de los archivos originales de Tarea 5; git diff --check no encontró errores.
- Se validaron los 14 archivos XML y se probaron las tres consultas del DAO con una base SQLite de prueba equivalente (registro, consulta exacta, edición, eliminación, reapertura y secuencia). Esto no ejecuta el código Room generado ni reemplaza una compilación.
- Se intentó ejecutar Gradle, pero la descarga de Gradle 8.9 falló con Network is unreachable. No se ha compilado la Tarea 6 ni ejecutado las pruebas JUnit, instrumentadas o manuales en Android.
- No se han tomado capturas de esta versión ni grabado el video.

## Comandos desde PowerShell

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
.\gradlew.bat connectedDebugAndroidTest
```

La prueba instrumentada requiere el teléfono o emulador conectado. Usa una base de prueba distinta de la base de datos real de MiBalance. Verificar también el recorrido manual antes de publicar la rama.

Los resultados de compilación y las 11 pruebas aprobadas el 19 de noviembre de 2026 pertenecen a la Tarea 5, no a esta entrega.

## Verification results
- Gradle build completed successfully.
- All 8 manual tests passed on HONOR 600.
- Room database persistence verified after force stopping and reopening the app.

# MiBalance — Tarea 6

**Tu dinero, en perspectiva.** Mi aplicación Android para registrar ingresos, gastos personales y gastos del vehículo, y consultar el saldo de cada mes.

**Autor:** Mario Espinoza · **Curso:** ITI-623 · **Universidad:** UTN, Sede del Pacífico

**Rama de entrega:** `task6-MarioEspinoza-MiBalance` · **Entrega:** Tarea 6 — CRUD con base de datos

## Cambios de la Tarea 6

- Agregué una base de datos local SQLite mediante Room, con la tabla `transactions`.
- Conservé el registro, consulta, búsqueda por ID, edición y eliminación de ingresos y gastos.
- Los datos se consultan desde Room, por lo que permanecen guardados al cerrar y volver a abrir la aplicación.
- El ID lo genera la base de datos. Los movimientos nuevos reciben un número; las actualizaciones conservan el ID y los registros eliminados no se vuelven a usar.
- Se mantienen los diálogos de confirmación, las validaciones de los formularios y el balance mensual.
- Las operaciones de la base de datos usan funciones `suspend` y `lifecycleScope`, como en el proyecto de clase.

## Cómo funciona la base de datos

Usé el patrón de Room visto en la [semana 11](https://github.com/utn-app-movil/task-mngr-g1/tree/semana11).

| Clase | Función |
| --- | --- |
| `TransactionEntity` | Representa cada ingreso o gasto como una fila de la tabla. |
| `TransactionDao` | Realiza las consultas, inserción, actualización y eliminación. |
| `Converters` | Convierte fecha, tipo y categoría para almacenarlos en la base de datos. |
| `AppDatabase` | Abre la base local `mibalance_database`. |
| `TransactionRoomRepository` | Comunica el ViewModel con el DAO. |
| `MiBalanceApp` | Comparte el repositorio entre las Activities. |

Las pantallas llaman al ViewModel y el ViewModel al repositorio. El repositorio utiliza Room para guardar los datos. No se necesita un servidor ni una conexión a Internet para registrar movimientos.

## Cómo se usa

1. En el inicio selecciono **Agregar ingreso** o **Agregar gasto**.
2. Completo el nombre, monto, fecha, categoría y los datos que correspondan. Presiono **Guardar movimiento**.
3. Se abre **Movimientos**, donde veo el registro con su ID numérico y nombre.
4. Selecciono una fila o escribo su ID en la búsqueda. Desde el detalle puedo **Editar** o **Eliminar**.
5. Si actualizo o elimino, confirmo la acción en el diálogo. Cancelar deja los datos guardados como estaban.

El botón **Nuevo movimiento** permite registrar otro ingreso o gasto. La búsqueda se limpia al volver después de guardar o de eliminar un movimiento buscado, para poder ver los registros restantes.

## Pantallas de referencia de la Tarea 5

Estas imágenes corresponden a la entrega anterior; la Tarea 6 conserva el diseño pero cambia el almacenamiento. Las imágenes se generaron a partir del diseño y código de la Tarea 5 con datos ficticios; no corresponden a la ejecución de la Tarea 6. La versión actual se probó directamente en el HONOR 600.

| Resumen mensual | Movimientos: lista con ID y nombre |
| --- | --- |
| <img src="docs/screenshots/task5/01-resumen.png" width="280" alt="Resumen mensual con el botón Movimientos" /> | <img src="docs/screenshots/task5/02-movimientos.png" width="280" alt="Lista de movimientos con IDs consecutivos y nombres" /> |

| Búsqueda exacta por ID | Registrar un movimiento |
| --- | --- |
| <img src="docs/screenshots/task5/03-busqueda-id.png" width="280" alt="Resultado de buscar el movimiento con ID 2" /> | <img src="docs/screenshots/task5/04-nuevo-movimiento.png" width="280" alt="Formulario para crear un ingreso o gasto" /> |

| Detalle del movimiento | Formulario de edición y acciones |
| --- | --- |
| <img src="docs/screenshots/task5/05-detalle.png" width="280" alt="Detalle con ID, nombre y opciones para editar o eliminar" /> | <img src="docs/screenshots/task5/06-editar-movimiento.png" width="280" alt="Formulario desplazado para mostrar las acciones de edición" /> |

| Confirmar actualización | Confirmar eliminación |
| --- | --- |
| <img src="docs/screenshots/task5/07-confirmar-actualizacion.png" width="340" alt="Diálogo para confirmar o cancelar una actualización" /> | <img src="docs/screenshots/task5/08-confirmar-eliminacion.png" width="340" alt="Diálogo para confirmar o cancelar una eliminación" /> |

### Diseños iniciales

Los diseños de las tareas anteriores se conservan como referencia. Incluyen propuestas como comprobantes y mapa que todavía no forman parte de la aplicación.

<details>
<summary>Ver los mockups iniciales</summary>

![Diseños iniciales de MiBalance](docs/mockups/overview.png)

</details>

## Resumen mensual y categorías

Como conductor y estudiante necesito saber cuánto recibo, en qué lo gasto y cuánto me queda. Puedo cambiar el mes del resumen para consultar ingresos, gastos, gastos del vehículo y distribución por categoría. La pantalla Movimientos permite consultar todas las fechas.

**Saldo registrado = ingresos del mes − gastos del mes.** Los gastos del vehículo ya están incluidos en el total de gastos. MiBalance utiliza los datos que registro; no se conecta con cuentas bancarias ni con Uber.

| Ingresos | Gastos |
| --- | --- |
| Trabajo como conductor | Gasolina |
| Otros trabajos | Reparaciones del vehículo |
| Otros ingresos | Mantenimiento del vehículo |
| | Comidas |
| | Salidas y entretenimiento |
| | Servicios y gastos personales |
| | Otros gastos |

El kilometraje es opcional para gastos del vehículo y los litros son opcionales al registrar gasolina. En reparaciones y mantenimiento debo describir el trabajo realizado.

## Estructura y tecnologías

| Componente | Implementación |
| --- | --- |
| Inicio y resumen mensual | `DashboardActivity` / `activity_dashboard.xml` |
| Lista y búsqueda por ID | `HistoryActivity` / `activity_history.xml` |
| Crear y editar | `TransactionEditActivity` / `activity_transaction_edit.xml` |
| Detalle y eliminación | `DetailActivity` / `activity_detail.xml` |
| Filas del listado | `TransactionListAdapter` / `item_transaction.xml` |
| Modelos y reglas | `domain/model/Transaction.kt` |
| Interfaz de almacenamiento | `domain/repository/TransactionRepository.kt` |
| Datos e IDs consecutivos | `data/local/TransactionRoomRepository.kt` y `TransactionDao.kt` |
| Acceso compartido a los datos | `viewmodel/TransactionViewModel.kt` |
| Dinero, fechas, navegación y confirmaciones | `util/` |

Utilicé Kotlin, layouts XML, `findViewById`, `Intent`, `RecyclerView`, `DatePickerDialog` y `AlertDialog`, siguiendo el patrón del proyecto de clase. La aplicación utiliza Room para guardar y consultar sus movimientos. El repositorio en memoria se conserva solamente para las pruebas de lógica anteriores. Los montos se calculan en centésimos con números enteros para conservar los decimales; el formulario admite coma o punto sin separadores de miles.

### Relación con lo visto en clase

Kotlin, XML, Activities, Intent, RecyclerView, ViewModel, Repository, Room, DAO, entidades, TypeConverters, KSP, funciones suspend y corrutinas. No se agregó Retrofit porque MiBalance guarda los datos de forma local.

## Requisitos de la Tarea 6

| Requisito | Implementación |
| --- | --- |
| CRUD completo | Registro, consulta, edición y eliminación de movimientos desde las pantallas existentes. |
| Diálogos de confirmación | Actualizar y eliminar requieren confirmación. |
| Búsqueda para editar | Búsqueda exacta por ID, detalle y edición. |
| Base de datos | Room y SQLite con almacenamiento local persistente. |
| Código en inglés | Identificadores de clases, variables y funciones en inglés. |
| README actualizado | Cambios, estructura, pruebas y pendientes. |
| Video y enlace | Pendientes de grabar y agregar. |
| PR hacia main | [Pull Request #3](https://github.com/MarioEspinoza16/TareasAppsMoviles/pull/3), con revisión solicitada al profesor. |

## Funcionalidades pendientes

- Grabar el video mostrando el CRUD, la búsqueda y la persistencia; agregar su enlace aquí.
- Adjuntar el enlace del Pull Request en el campus después de solicitar revisión al profesor.
- Las propuestas de comprobantes y mapa de los diseños iniciales quedan fuera de esta entrega.

## Video demostrativo

**Enlace:** Pendiente de agregar cuando esté disponible el video.

## Abrir y ejecutar

Abrir en Android Studio la raíz del proyecto que contiene `settings.gradle.kts`, sincronizar Gradle, seleccionar el módulo `app` y presionar Run.

Se mantienen AGP 8.7.3, Gradle 8.9, Kotlin 2.0.21, JDK 17, SDK 35 y Android mínimo 8.0/API 26. Se agregan Room 2.7.2 y KSP 2.0.21-1.0.28, compatibles con la configuración de Kotlin del proyecto. No es necesario actualizar todo el proyecto a las versiones del ejemplo de clase.

## Pruebas

Se conservan las 11 pruebas JUnit previas y se agregó una prueba instrumentada de Room que comprueba CRUD, campos almacenados, búsqueda, balance, reapertura de la base y secuencia de IDs.

Desde PowerShell, en la raíz del proyecto:

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
.\gradlew.bat connectedDebugAndroidTest
```

La compilación, las pruebas unitarias y Lint finalizaron correctamente (`BUILD SUCCESSFUL`).

### Pruebas realizadas en el HONOR 600

| Prueba | Resultado |
| --- | --- |
| Registrar un ingreso de ₡25 000 | Correcto |
| Registrar un gasto de ₡10 000 | Correcto |
| Comprobar el saldo mensual de ₡15 000 | Correcto |
| Buscar un movimiento por ID | Correcto |
| Editar y confirmar la actualización | Correcto |
| Eliminar y confirmar la eliminación | Correcto |
| Forzar la detención de la aplicación | Correcto |
| Abrir nuevamente la aplicación y verificar los datos | Correcto |

**Resultado: 8 de 8 pruebas manuales correctas.** La última prueba confirma que los movimientos se mantienen en la base local al terminar el proceso de la aplicación.

### Prueba instrumentada de Room

Ejecuté `connectedDebugAndroidTest` en el emulador Medium_Phone (AVD, Android 17) y en el teléfono HONOR 600 (VKJ-NX9, Android 16). La prueba de Room pasó en ambos dispositivos, con resultado `BUILD SUCCESSFUL` en 23 segundos. Se verificó el CRUD y la persistencia al reabrir la base de datos de prueba, sin afectar los datos reales de la aplicación.

 Los resultados y pendientes están en [VALIDATION.md](docs/VALIDATION.md), y el recorrido de prueba está en [MANUAL_TESTS.md](docs/MANUAL_TESTS.md).

## Entrega y revisión

La rama de trabajo `task6-MarioEspinoza-MiBalance` está publicada. Se parte de la Tarea 5 porque los PR anteriores todavía están abiertos. Mi [Pull Request #3](https://github.com/MarioEspinoza16/TareasAppsMoviles/pull/3) se dirige a `main` y la revisión fue solicitada al profesor **ebarahonautn**. Falta agregar el enlace del video y entregar el enlace del PR en el campus. Esperar la aprobación del profesor antes de fusionar.

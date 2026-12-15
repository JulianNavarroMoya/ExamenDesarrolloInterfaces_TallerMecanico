# Taller AutoPlus

Aplicación de escritorio en JavaFX para gestionar los vehículos de un taller mecánico y sus
reparaciones. Permite consultar el listado de vehículos, buscar, dar de alta, borrar, ver la
ficha de cada vehículo y registrar reparaciones.

Los datos **no se guardan en ningún sitio**: viven en memoria mientras la aplicación está abierta
y se pierden al cerrarla. No hay base de datos ni ficheros de datos.

Alumno: **Julián Navarro Moya**.

## Requisitos

| Herramienta | Versión |
|---|---|
| Java | JDK 27 |
| JavaFX | 21.0.6 (lo descarga Maven) |
| Maven | 3.8.5 (incluido mediante Maven Wrapper) |

No hace falta instalar JavaFX ni tener Maven en el `PATH`: el proyecto usa el wrapper `mvnw` /
`mvnw.cmd` y las dependencias del `pom.xml`. El código se compila con `release 21`.

## Cómo compilar

Windows:

```
.\mvnw.cmd clean compile
```

Linux o macOS:

```
./mvnw clean compile
```

## Cómo ejecutar

```
.\mvnw.cmd javafx:run
```

También se puede abrir el proyecto con IntelliJ IDEA y ejecutar la clase
`org.example.ejerciciopractico_desarrollointerfaces.App`.

## Ventanas

### Ventana principal

- Tabla con la **matrícula**, el **tipo** y el **propietario** de todos los vehículos.
- **Búsqueda** por una parte de la matrícula y **filtro por tipo** (Todos, Turismo, Furgoneta,
  Moto). El listado se actualiza al escribir o al cambiar el filtro.
- Botones **Ficha**, **Borrar** y **Alta**. Los botones Ficha y Borrar están deshabilitados
  mientras no haya un vehículo seleccionado.
- **Borrar** pide confirmación antes de eliminar el vehículo y su historial.
- Panel de **resumen** siempre visible con el número de vehículos de cada tipo y el total
  facturado por el taller.

### Ventana de alta de vehículo

Formulario con matrícula, tipo, fecha de matriculación, propietario y teléfono.

- Matrícula, tipo y propietario son obligatorios.
- La fecha de matriculación y el teléfono son opcionales.
- El teléfono solo admite números.
- Si los datos no son correctos se muestra un aviso y no se guarda nada.
- Botones **Guardar** y **Cerrar**.

### Ventana de ficha de vehículo

- Datos del vehículo: matrícula, tipo, fecha de matriculación, propietario y teléfono.
- **Historial de reparaciones** en una tabla con fecha, motivo e importe.
- Formulario de **Nueva reparación** con fecha, motivo e importe. Al registrarla aparece en el
  historial al momento y se actualizan los totales. Los tres campos son obligatorios y el
  importe debe ser un número positivo.
- **Reparaciones** y **coste total** del vehículo seleccionado.
- Botones **Guardar** y **Cerrar**.

## Cómo se navega

```
Ventana principal ──► Alta de vehículo ──► Ventana principal
                  └─► Ficha de vehículo ─► Ventana principal
```

Las ventanas de alta y de ficha se abren como ventanas modales sobre la principal. Al cerrarse,
la ventana principal vuelve a leer los datos, de modo que el listado y el resumen reflejan los
cambios inmediatamente.

## Datos de ejemplo

La aplicación arranca con 7 vehículos repartidos entre los tres tipos y 7 reparaciones:

| Matrícula | Tipo | Fecha matriculación | Propietario | Teléfono |
|---|---|---|---|---|
| 1234ABC | Turismo | 20/06/2018 | Javier Ortega | 600555666 |
| 5678DEF | Turismo | 10/02/2020 | Lucía Márquez | 611222333 |
| 6789STU | Turismo | 25/01/2023 | Marta Iglesias | 666777888 |
| 9012GHI | Furgoneta | 05/11/2016 | Transportes Ruiz S.L. | 622333444 |
| 3456JKL | Furgoneta | 30/09/2021 | Andrés Molina | 633444555 |
| 7890MNO | Moto | 12/04/2019 | Sara Domínguez | 644555666 |
| 2345PQR | Moto | 18/07/2022 | Iván Castro | 655666777 |

Reparaciones del vehículo `1234ABC`: «Cambio de frenos» 180,50 € (14/02/2025) y «Revisión
pre-ITV» 65,00 € (02/03/2025). Total facturado al arrancar: **1.316,00 €**.

El resumen de la ventana principal cuenta siempre todos los vehículos del taller, aunque haya una
búsqueda o un filtro activos.

## Estructura del proyecto

```
src/main/java/
├── module-info.java
└── org/example/ejerciciopractico_desarrollointerfaces/
    ├── App.java                      arranque y carga de la ventana principal
    ├── controllers/
    │   ├── PrincipalController.java  listado, búsqueda, resumen y baja
    │   ├── AltaVehiculoController.java
    │   └── FichaVehiculoController.java
    ├── services/
    │   └── VehiculoService.java      filtros, totales y validaciones
    ├── dao/
    │   └── VehiculoDAO.java          almacenamiento en memoria
    └── models/
        ├── Vehiculo.java
        └── Reparacion.java

src/main/resources/org/example/ejerciciopractico_desarrollointerfaces/
├── principal.fxml
├── alta-vehiculo.fxml
├── ficha-vehiculo.fxml
└── estilos.css
```

- **`models`**: `Vehiculo` guarda matrícula, tipo, fecha de matriculación, propietario, teléfono y
  su lista de reparaciones. `Reparacion` guarda fecha, motivo e importe.
- **`dao`**: `VehiculoDAO` mantiene una `ObservableList` con los vehículos. La lista es estática
  para que las tres ventanas trabajen sobre los mismos datos sin pasar objetos entre ellas. Tiene
  los métodos `findAll()`, `save()`, `delete()` y `update()`, sin conexiones ni SQL.
- **`services`**: `VehiculoService` concentra las reglas: búsqueda, conteo por tipo, totales y
  validaciones de vehículos y de reparaciones.
- **`controllers`**: un controlador por ventana. Las vistas están escritas a mano en FXML.

## Diseño

- Azul `#1F3A5F` para la cabecera y los botones principales; amarillo `#F5B700` para las acciones
  destacadas y los elementos seleccionados.
- Una sola tipografía en toda la aplicación: 22 pt en negrita para los títulos, 16 pt para los
  subtítulos y 14 pt para el texto.
- Cabecera común en las tres ventanas con el nombre «Taller AutoPlus» y el nombre del alumno.
- Hoja de estilos compartida (`estilos.css`).

## Detalles de comportamiento

- Los importes se muestran con dos decimales y el separador decimal de la configuración regional
  del sistema (en español, `180,50 €`). Al escribir se admite coma o punto (`120,50` o `120.50`).
- Las fechas se muestran como `dd/MM/yyyy`.
- La matrícula se guarda en mayúsculas.
- No hay persistencia: al cerrar y volver a abrir la aplicación se recuperan los 7 vehículos de
  ejemplo.

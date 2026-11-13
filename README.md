# MisMascotas

Aplicación Android para la gestión integral de mascotas: registro de cada mascota, su salud, vacunas y cuidados.
Proyecto del curso Desarrollo de Aplicaciones Móviles, Universidad de Huánuco.

## Tecnologías

- Android Studio, lenguaje Java
- Paquete: `org.mismascotas`
- Android 8.0 (API 26) o superior
- RecyclerView para las listas
- Room (SQLite) para guardar los datos en el teléfono
- Arquitectura MVC

## Instalación y ejecución

1. Clonar el repositorio:
   ```
   git clone https://github.com/MASKED782/MisMascotas.git
   ```
2. Abrir la carpeta `MisMascotas` en Android Studio (File → Open).
3. Esperar a que termine la sincronización de Gradle.
4. Elegir un emulador o un celular con Android 8.0 o superior y pulsar **Run ▶**.

## Módulos terminados

| Módulo | Estado |
|---|---|
| Interfaz y navegación entre pantallas | Hecho |
| Registro de mascotas guardado en Room | Hecho |
| Listado y detalle de mascotas desde Room | Hecho |
| Registro de vacunas por mascota | En proceso |

El detalle de todos los módulos, sus pesos y el porcentaje de avance está en [PLAN_DE_AVANCE.docx](PLAN_DE_AVANCE.docx).
La bitácora de la semana está en [BITACORA.docx](BITACORA.docx).

## Estructura MVC

```
app/src/main/java/org/mismascotas/
├── model/        Mascota (Entity), MascotaDao, AppDatabase
├── view/         MascotaAdapter
└── controller/   Activities (eventos, navegación y llamadas al DAO)
app/src/main/res/layout/   layouts XML
```

Las consultas a la base de datos están solo en el DAO y se ejecutan en un hilo secundario con `ExecutorService`; las Activities actualizan la pantalla con `runOnUiThread`.

## Pantallas (Activities)

| Activity | Descripción |
|---|---|
| `MainActivity` | Pantalla de inicio con Toolbar y menú de opciones |
| `RegistroMascotaActivity` | Formulario de registro de mascota (guarda en Room) |
| `RegistroVacunaActivity` | Formulario de registro de vacuna |
| `ListaMascotasActivity` | Lista de mascotas guardadas (RecyclerView) |
| `DetalleMascotaActivity` | Detalle de la mascota seleccionada |

## Capturas del avance (Hito 2)

### 08. Registro de mascota
<img src="evidencias/capturas/08_registro_mascota_room.png" width="250">

### 09. Mascota guardada en la base de datos
<img src="evidencias/capturas/09_mascota_guardada_room.png" width="250">

### 10. Listado de mascotas desde Room
<img src="evidencias/capturas/10_listado_mascotas_room.png" width="250">

### 11. Detalle de la mascota
<img src="evidencias/capturas/11_detalle_mascota_room.png" width="250">

## Capturas del Hito 1

| Inicio | Menú | Registro de mascota |
|---|---|---|
| <img src="evidencias/capturas/01_inicio.png" width="200"> | <img src="evidencias/capturas/02_menu.png" width="200"> | <img src="evidencias/capturas/03_registro_mascota.png" width="200"> |

| Validación | Registro de vacuna | Lista | Detalle |
|---|---|---|---|
| <img src="evidencias/capturas/04_validacion_campos_vacios.png" width="160"> | <img src="evidencias/capturas/05_registro_vacuna.png" width="160"> | <img src="evidencias/capturas/06_lista_mascotas.png" width="160"> | <img src="evidencias/capturas/07_detalle_mascota.png" width="160"> |

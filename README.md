# MisMascotas

Aplicación Android para la gestión integral de mascotas.
Proyecto del curso Desarrollo de Aplicaciones Móviles, Universidad de Huánuco.

**Hito 1:** interfaces de usuario y navegación entre Activities.

## Tecnología

- Android Studio, lenguaje Java
- Paquete: `org.mismascotas`
- Android 8.0 (API 26) o superior
- Arquitectura MVC

## Pantallas (Activities)

| Activity | Descripción |
|---|---|
| `MainActivity` | Pantalla de inicio con Toolbar y menú de opciones |
| `RegistroMascotaActivity` | Formulario de registro de mascota |
| `RegistroVacunaActivity` | Formulario de registro de vacuna |
| `ListaMascotasActivity` | Lista de mascotas con RecyclerView |
| `DetalleMascotaActivity` | Detalle de la mascota seleccionada |

## Estructura MVC

```
app/src/main/java/org/mismascotas/
├── model/        Mascota, DatosEjemplo (lista de ejemplo)
├── view/         MascotaAdapter
└── controller/   Activities (eventos y navegación)
app/src/main/res/layout/   layouts XML
```

## Navegación

- El menú de la pantalla de inicio abre **Mis mascotas**, **Registrar mascota** y **Registrar vacuna** con Intents explícitos.
- Al tocar una mascota de la lista se abre su detalle; los datos se envían con `putExtra`.
- Los formularios validan los campos vacíos al presionar **Guardar**. Los datos todavía no se almacenan.

## Capturas

### 01. Inicio
<img src="evidencias/capturas/01_inicio.png" width="250">

### 02. Menú de opciones
<img src="evidencias/capturas/02_menu.png" width="250">

### 03. Registro de mascota
<img src="evidencias/capturas/03_registro_mascota.png" width="250">

### 04. Validación de campos vacíos
<img src="evidencias/capturas/04_validacion_campos_vacios.png" width="250">

### 05. Registro de vacuna
<img src="evidencias/capturas/05_registro_vacuna.png" width="250">

### 06. Lista de mascotas (RecyclerView)
<img src="evidencias/capturas/06_lista_mascotas.png" width="250">

### 07. Detalle de la mascota
<img src="evidencias/capturas/07_detalle_mascota.png" width="250">

## Bitácora

Ver [BITACORA.md](BITACORA.md).

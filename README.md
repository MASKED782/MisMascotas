# MisMascotas

Aplicación Android para la gestión integral de mascotas: registro de cada mascota, sus vacunas, visitas veterinarias y medicamentos, un historial médico ordenado y consejos de cuidado según la especie.
Proyecto del curso Desarrollo de Aplicaciones Móviles, Universidad de Huánuco.

## Documentación (Word)

| Documento | Archivo |
|---|---|
| Análisis y Diseño (requerimientos y UML reformulados) | [documentacion/01_Analisis_y_Diseno_MisMascotas.docx](documentacion/01_Analisis_y_Diseno_MisMascotas.docx) |
| Informe de Desarrollo y Pruebas | [documentacion/02_Informe_Desarrollo_y_Pruebas_MisMascotas.docx](documentacion/02_Informe_Desarrollo_y_Pruebas_MisMascotas.docx) |
| Manual de Instalación y Uso | [documentacion/03_Manual_Instalacion_y_Uso_MisMascotas.docx](documentacion/03_Manual_Instalacion_y_Uso_MisMascotas.docx) |

Los diagramas UML están en [documentacion/diagramas](documentacion/diagramas): archivos `.drawio` (se abren en draw.io / app.diagrams.net) y su imagen `.png`.
Los scripts de la base de datos están en [base_de_datos](base_de_datos).

## Tecnologías

- Android Studio, lenguaje Java, paquete `org.mismascotas`
- Android 8.0 (API 26) o superior
- Room 2.8.5 (SQLite) para guardar los datos en el teléfono, versión 5 de la base de datos
- RecyclerView para las listas
- Arquitectura MVC
- JUnit 4 para las pruebas unitarias (28 pruebas)

## Módulos

| Módulo | Estado |
|---|---|
| Interfaz y navegación (Toolbar y menú) | Hecho |
| Registro, listado, detalle, edición y eliminación de mascotas | Hecho |
| Reglas de negocio con pruebas unitarias | Hecho |
| Vacunas | Hecho |
| Visitas veterinarias | Hecho |
| Medicamentos y total de tomas | Hecho |
| Historial médico | Hecho |
| Consejos de cuidado por especie | Hecho |
| Scripts de base de datos | Hecho |

## Instalación y ejecución

1. Clonar el repositorio:
   ```
   git clone https://github.com/MASKED782/MisMascotas.git
   ```
2. Abrir la carpeta `MisMascotas` en Android Studio (File → Open) y esperar la sincronización de Gradle.
3. Elegir un emulador o un celular con Android 8.0 o superior y pulsar **Run ▶**.
4. La base de datos se crea sola al abrir la aplicación. Para cargar datos de prueba, seguir el Manual de Instalación y Uso (sección 3.4).

No se necesita usuario ni contraseña.

## Estructura MVC

```
app/src/main/java/org/mismascotas/
├── model/        Entidades (Mascota, Vacuna, VisitaVeterinaria, Medicamento, Consejo),
│                 DAO, AppDatabase, ReglasMascota, ReglasSalud, HistorialMedico,
│                 EventoHistorial, ConsejosIniciales
├── view/         Adapters de los RecyclerView
└── controller/   Activities (eventos, validaciones, navegación y llamadas al DAO)
app/src/main/res/layout/   layouts XML (vista)
app/src/test/              pruebas unitarias
base_de_datos/             scripts SQL de estructura y datos de ejemplo
documentacion/             documentos Word y diagramas UML
evidencias/capturas/       capturas de cada módulo
```

Las consultas a la base de datos están solo en los DAO y se ejecutan en un hilo secundario con `ExecutorService`; las Activities actualizan la pantalla con `runOnUiThread`.

## Pantallas (Activities)

| Activity | Descripción |
|---|---|
| `MainActivity` | Inicio con Toolbar y menú de opciones |
| `ListaMascotasActivity` | Lista de mascotas en orden alfabético |
| `DetalleMascotaActivity` | Detalle con vacunas, visitas y medicamentos |
| `RegistroMascotaActivity` | Registro y edición de mascota |
| `RegistroVacunaActivity` | Registro de vacuna |
| `RegistroVisitaActivity` | Registro de visita veterinaria |
| `RegistroMedicamentoActivity` | Registro de medicamento |
| `HistorialActivity` | Historial médico de la mascota |
| `ConsejosActivity` | Consejos de cuidado por especie |

## Capturas

| Detalle con visitas | Medicamentos | Historial médico | Consejos |
|---|---|---|---|
| <img src="evidencias/capturas/33_visitas_detalle.png" width="170"> | <img src="evidencias/capturas/36_medicamentos_detalle.png" width="170"> | <img src="evidencias/capturas/37_historial_medico.png" width="170"> | <img src="evidencias/capturas/39_consejos_especie.png" width="170"> |

Todas las capturas están en [evidencias/capturas](evidencias/capturas).

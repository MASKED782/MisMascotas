# Bitácora de desarrollo

## Entrada 1 · 10/11/2026 · Proyecto inicial

**Qué se avanzó:** se creó el proyecto MisMascotas en Java con el paquete `org.mismascotas`, API mínima 26 y la pantalla de inicio (`MainActivity`) dentro del paquete `controller`.

**Dificultad:** al compilar por primera vez apareció el error `java.io.IOException: Invalid file path`.

**Solución:** el archivo `local.properties` tenía mal escrita la ruta del SDK (las barras invertidas sin escapar). Se corrigió a `sdk.dir=C\:\\Users\\...\\Android\\Sdk` y el proyecto compiló.

## Entrada 2 · 10/11/2026 · Pantalla de inicio, Toolbar y menú

**Qué se avanzó:** se agregó la Toolbar (`mi_toolbar.xml`) con `<include>` y `setSupportActionBar`, y el menú de opciones `menu_principal.xml` con tres ítems.

**Dificultades:**
1. El texto de la pantalla de inicio quedaba pegado al borde aunque el layout tenía `android:padding`.
2. Al abrir el menú, las opciones salían en blanco sobre fondo claro y no se leían.

**Solución:**
1. El código de `EdgeToEdge` (`v.setPadding(...)`) reemplaza el padding del layout raíz. Se usaron márgenes en los TextView.
2. El tema oscuro de la Toolbar también se aplicaba al menú desplegable. Se agregó `app:popupTheme="@style/ThemeOverlay.AppCompat.Light"` a la Toolbar.

## Entrada 3 · 10/11/2026 · Repositorio en GitHub Desktop

**Qué se avanzó:** se hicieron los primeros commits del proyecto.

**Dificultad:** al usar "New repository" en GitHub Desktop se creó una carpeta `appmascotas` dentro del proyecto, con su propio repositorio y un commit "Initial commit", en lugar de usar la carpeta del proyecto. Además, los primeros commits quedaron sin el prefijo `feat:`.

**Solución:** se agregó la carpeta correcta con "File → Add local repository" y la carpeta `appmascotas` no se incluyó en los commits. Desde el tercer commit se usaron los prefijos `feat:`, `style:` y `docs:`.

## Entrada 4 · 10/11/2026 · Formularios, RecyclerView y detalle

**Qué se avanzó:** formularios de registro de mascota y de vacuna con validación de campos vacíos, modelo `Mascota` con una lista de 5 ejemplos, RecyclerView con `MascotaAdapter` y pantalla de detalle que recibe los datos con `putExtra`.

**Dificultad:** los botones, el RadioButton y el CheckBox salían de color morado (el color por defecto del tema) y no combinaban con la Toolbar verde.

**Solución:** se definió `colorPrimary` con el color `verde_mascota` en `themes.xml` (y en `values-night`), así todos los controles usan el mismo color.

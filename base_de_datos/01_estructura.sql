-- Base de datos: mismascotas.db (SQLite, creada por Room en la version 5)

CREATE TABLE IF NOT EXISTS `mascotas` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `nombre` TEXT,
    `especie` TEXT,
    `raza` TEXT,
    `sexo` TEXT,
    `peso` REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS `vacunas` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `mascotaId` INTEGER NOT NULL,
    `nombre` TEXT,
    `dosis` TEXT,
    `fecha` TEXT,
    `lote` TEXT
);

CREATE TABLE IF NOT EXISTS `visitas` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `mascotaId` INTEGER NOT NULL,
    `fecha` TEXT,
    `veterinario` TEXT,
    `motivo` TEXT,
    `diagnostico` TEXT,
    `costo` REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS `medicamentos` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `mascotaId` INTEGER NOT NULL,
    `nombre` TEXT,
    `dosis` TEXT,
    `frecuenciaHoras` INTEGER NOT NULL,
    `fechaInicio` TEXT,
    `dias` INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS `consejos` (
    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    `especie` TEXT,
    `titulo` TEXT,
    `descripcion` TEXT
);

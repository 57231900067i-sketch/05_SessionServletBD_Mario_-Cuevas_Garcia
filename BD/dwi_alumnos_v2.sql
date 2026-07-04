-- =============================================
-- Sistema UTCH v2 — Mario Cuevas García 9A
-- =============================================

CREATE DATABASE IF NOT EXISTS dwi_alumnos;
USE dwi_alumnos;

-- Usuario MySQL
CREATE USER IF NOT EXISTS 'dwi'@'localhost' IDENTIFIED BY 'dwi';
GRANT ALL PRIVILEGES ON dwi_alumnos.* TO 'dwi'@'localhost';
FLUSH PRIVILEGES;

-- Tabla alumnos (ya existe, solo si no está)
CREATE TABLE IF NOT EXISTS alumnos (
    NL      INT PRIMARY KEY,
    Nombre  VARCHAR(80) NOT NULL,
    Paterno VARCHAR(80) NOT NULL,
    Materno VARCHAR(80) NOT NULL,
    Ddi     DOUBLE NOT NULL DEFAULT 0,
    Dwi     DOUBLE NOT NULL DEFAULT 0,
    Ecbd    DOUBLE NOT NULL DEFAULT 0
);

INSERT IGNORE INTO alumnos VALUES (1,'Mario','Cuevas','García',9,9,9);
INSERT IGNORE INTO alumnos VALUES (2,'Maria','García','López',9,8,8);
INSERT IGNORE INTO alumnos VALUES (3,'Porfirio','Martínez','Hernández',7,8,7);

-- Tabla usuarios (nueva en v2)
CREATE TABLE IF NOT EXISTS usuarios (
    id                   INT AUTO_INCREMENT PRIMARY KEY,
    nombre               VARCHAR(80)  NOT NULL,
    ap_paterno           VARCHAR(80)  NOT NULL,
    ap_materno           VARCHAR(80)  DEFAULT '',
    correo               VARCHAR(120) NOT NULL UNIQUE,
    password             VARCHAR(255) NOT NULL,
    codigo_verificacion  VARCHAR(10)  DEFAULT NULL,
    status               ENUM('activo','inactivo','suspendido') DEFAULT 'inactivo',
    fecha_registro       TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Usuario admin inicial (status activo, sin verificación)
INSERT IGNORE INTO usuarios
    (nombre, ap_paterno, ap_materno, correo, password, status)
VALUES
    ('Mario', 'Cuevas', 'García', '57231900067_i@utrng.edu.mx', 'admin123', 'activo');

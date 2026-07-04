CREATE DATABASE IF NOT EXISTS dwi_alumnos;
USE dwi_alumnos;

CREATE USER IF NOT EXISTS 'dwi'@'localhost' IDENTIFIED BY 'dwi';
GRANT ALL PRIVILEGES ON dwi_alumnos.* TO 'dwi'@'localhost';
FLUSH PRIVILEGES;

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

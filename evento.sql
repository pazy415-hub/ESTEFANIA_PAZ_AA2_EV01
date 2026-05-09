CREATE DATABASE showpass;

USE showpass;

CREATE TABLE evento_circo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    departamento VARCHAR(50),
    municipio VARCHAR(50),
    tipo_silleteria VARCHAR(50),
    valor DOUBLE,
    fecha_inicio DATE,
    fecha_fin DATE,
    estado VARCHAR(20) DEFAULT 'ACTIVO'
);
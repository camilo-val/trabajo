CREATE DATABASE IF NOT EXISTS atuendos_db;
USE atuendos_db;

CREATE TABLE IF NOT EXISTS clientes (
    identificacion VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS empleados (
    identificacion VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    cargo VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS prendas (
    referencia VARCHAR(20) PRIMARY KEY,
    tipo VARCHAR(30) NOT NULL,
    color VARCHAR(30) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    talla VARCHAR(10) NOT NULL,
    valor_alquiler DECIMAL(10,2) NOT NULL,
    pedreria BOOLEAN NULL,
    largo BOOLEAN NULL,
    cantidad_piezas INT NULL,
    tipo_traje VARCHAR(30) NULL,
    accesorio VARCHAR(30) NULL,
    nombre_disfraz VARCHAR(100) NULL
);

CREATE TABLE IF NOT EXISTS servicios_alquiler (
    numero INT PRIMARY KEY,
    fecha_solicitud DATE NOT NULL,
    fecha_alquiler DATE NOT NULL,
    id_empleado VARCHAR(20) NOT NULL,
    id_cliente VARCHAR(20) NOT NULL,
    FOREIGN KEY (id_empleado) REFERENCES empleados(identificacion),
    FOREIGN KEY (id_cliente) REFERENCES clientes(identificacion)
);

CREATE TABLE IF NOT EXISTS detalle_servicio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_servicio INT NOT NULL,
    referencia_prenda VARCHAR(20) NOT NULL,
    FOREIGN KEY (numero_servicio) REFERENCES servicios_alquiler(numero),
    FOREIGN KEY (referencia_prenda) REFERENCES prendas(referencia)
);

CREATE TABLE IF NOT EXISTS lavanderia_queue (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    referencia_prenda VARCHAR(20) NOT NULL,
    prioridad BOOLEAN NOT NULL,
    enviada BOOLEAN NOT NULL DEFAULT FALSE,
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (referencia_prenda) REFERENCES prendas(referencia)
);

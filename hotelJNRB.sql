-- Base de datos de la práctica del Tema 2
CREATE DATABASE IF NOT EXISTS hotelJNRB CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE hotelJNRB;

CREATE TABLE IF NOT EXISTS clienteJNRB (
  idCliente INT NOT NULL AUTO_INCREMENT,
  nombre    VARCHAR(50)  NOT NULL,
  apellidos VARCHAR(100) NOT NULL,
  email     VARCHAR(100) NOT NULL,
  dni       VARCHAR(9)   NOT NULL,
  clave     VARCHAR(100) NOT NULL,
  PRIMARY KEY (idCliente)
) ENGINE = InnoDB;

-- Datos de ejemplo (resultado de ejecutar TestHotelJNRB)
INSERT IGNORE INTO clienteJNRB (idCliente, nombre, apellidos, email, dni, clave) VALUES
  (1, 'Javier Nicolás', 'Rodríguez Barrios', 'javier@example.com', '11111111H', 'clave1'),
  (2, 'María', 'López García', 'maria.lopez@example.com', '22222222J', 'clave2'),
  (3, 'Carlos', 'Pérez Ruiz', 'carlos@example.com', '33333333P', 'clave3');

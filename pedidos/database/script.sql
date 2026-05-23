CREATE DATABASE IF NOT EXISTS evaluacion_springboot_relaciones;

USE evaluacion_springboot_relaciones;

-- Datos de ejemplo para categorías
INSERT INTO categoria (nombre) VALUES ('Bebidas');
INSERT INTO categoria (nombre) VALUES ('Comidas');
INSERT INTO categoria (nombre) VALUES ('Postres');

-- Datos de ejemplo para clientes
INSERT INTO cliente (nombres, apellidos, correo, telefono, direccion)
VALUES ('Juan', 'Perez', 'juan.perez@gmail.com', '987654321', 'Av. Lima 123');

INSERT INTO cliente (nombres, apellidos, correo, telefono, direccion)
VALUES ('Maria', 'Lopez', 'maria.lopez@gmail.com', '912345678', 'Jr. Arequipa 456');

-- Datos de ejemplo para productos
INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id)
VALUES ('Gaseosa', 'Gaseosa personal de 500 ml', 3.5, 20, 1);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id)
VALUES ('Hamburguesa', 'Hamburguesa clásica con papas', 12.0, 15, 2);

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id)
VALUES ('Torta de Chocolate', 'Porción individual de torta', 6.0, 10, 3);
-- Insertar Clientes
INSERT INTO CLIENTES (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('11111111A', 'Juan', 'Pérez', 'López', '1959-09-12');
INSERT INTO CLIENTES (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('22222222B', 'Raúl', 'Canales', 'Rodriguez', '1985-03-01');
INSERT INTO CLIENTES (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('33333333C', 'Elena', 'Ruiz', 'Herrera', '2010-05-10');
INSERT INTO CLIENTES (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('44444444D', 'Raquel', 'Ruiz', 'Herrera', '2002-06-21');
INSERT INTO CLIENTES (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES ('55555555E', 'María', 'Sánchez', 'Torres', '1999-08-08');

-- Insertar Cuentas Bancarias
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('11111111A', 'PREMIUM', 150000.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('11111111A', 'NORMAL', 20000.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('22222222B', 'NORMAL', 50000.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('22222222B', 'JUNIOR', 300.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('33333333C', 'JUNIOR', 300.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('44444444D', 'NORMAL', 75000.0);
INSERT INTO CUENTAS_BANCARIAS (dni_cliente, tipo_cuenta, total) VALUES ('55555555E', 'PREMIUM', 120000.0);
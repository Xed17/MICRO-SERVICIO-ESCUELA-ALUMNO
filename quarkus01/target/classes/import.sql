-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;

INSERT INTO escuela (nombre) VALUES ('Ingeniería de Sistemas');
INSERT INTO escuela (nombre) VALUES ('Medicina Humana');
INSERT INTO escuela (nombre) VALUES ('Contabilidad');

INSERT INTO alumno (escuela_id, dni, apellidos, nombres, fecha_nac, direccion, telefono, correo)
VALUES (1, '12345678', 'García López', 'Juan Carlos', '2000-05-15', 'Av. Lima 123', '987654321', 'juan@upeu.pe');

INSERT INTO alumno (escuela_id, dni, apellidos, nombres, fecha_nac, direccion, telefono, correo)
VALUES (2, '87654321', 'Mamani Quispe', 'María Elena', '2001-08-20', 'Jr. Cusco 456', '912345678', 'maria@upeu.pe');

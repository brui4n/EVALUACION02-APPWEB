-- ===========================
--  BASE DE DATOS
-- Proyecto EVA2 - Gestión de Pacientes
-- ===========================

CREATE DATABASE IF NOT EXISTS eva2;
USE eva2;

-- =====================================
-- ️ Tabla: Recepcionista
-- =====================================
CREATE TABLE recepcionista (
                               id INT AUTO_INCREMENT PRIMARY KEY,
                               nombre VARCHAR(100) NOT NULL,
                               email VARCHAR(100) UNIQUE NOT NULL,
                               password VARCHAR(255) NOT NULL
);


-- =====================================
-- ️ Tabla: Paciente
-- =====================================
CREATE TABLE paciente (
                          id_paciente INT AUTO_INCREMENT PRIMARY KEY,
                          dni VARCHAR(20) UNIQUE NOT NULL,
                          nombres VARCHAR(100) NOT NULL,
                          apellidos VARCHAR(100) NOT NULL,
                          fecha_nacimiento DATE,
                          sexo ENUM('MASCULINO', 'FEMENINO'),
                          direccion VARCHAR(150),
                          telefono VARCHAR(20),
                          correo VARCHAR(100),
                          estado ENUM('ACTIVO', 'INACTIVO') DEFAULT 'ACTIVO'
);

-- =====================================
-- Tabla: Historia Clínica
-- =====================================
CREATE TABLE historia_clinica (
                                  id_historia INT AUTO_INCREMENT PRIMARY KEY,
                                  id_paciente INT,
                                  fecha_apertura DATE DEFAULT CURRENT_DATE,
                                  observaciones VARCHAR(255),
                                  FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente)
);


-- =====================================
--  Tabla: Antecedente Médico
-- =====================================
CREATE TABLE antecedente_medico (
                                    id_antecedente_medico INT AUTO_INCREMENT PRIMARY KEY,
                                    id_historia INT,
                                    tipo ENUM('ALERGIAS', 'ENFERMEDADES_PREVIAS', 'CIRUGIAS'),
                                    descripcion VARCHAR(255),
                                    FOREIGN KEY (id_historia) REFERENCES historia_clinica(id_historia)
);



-- INSERCIONES DE DATOS

-- Pacientes
INSERT INTO paciente (dni, nombres, apellidos, fecha_nacimiento, sexo, direccion, telefono, correo, estado)
VALUES
    ('12345678', 'Juan', 'Pérez', '1995-06-10', 'MASCULINO', 'Av. Los Olivos 123', '987654321', 'juan.perez@mail.com', 'ACTIVO'),
    ('87654321', 'María', 'Gómez', '1998-11-22', 'FEMENINO', 'Jr. Lima 456', '976543210', 'maria.gomez@mail.com', 'ACTIVO'),
    ('11223344', 'Carlos', 'Ramírez', '1990-02-15', 'MASCULINO', 'Av. Arequipa 789', '985432109', 'carlos.ramirez@mail.com', 'ACTIVO'),
    ('55667788', 'Lucía', 'Torres', '2000-08-05', 'FEMENINO', 'Jr. Puno 321', '974321098', 'lucia.torres@mail.com', 'INACTIVO'),
    ('99887766', 'Miguel', 'Sánchez', '1985-12-30', 'MASCULINO', 'Av. Javier Prado 456', '965432107', 'miguel.sanchez@mail.com', 'ACTIVO'),
    ('33445566', 'Sofía', 'Vega', '1997-07-18', 'FEMENINO', 'Jr. Cusco 987', '976543219', 'sofia.vega@mail.com', 'ACTIVO'),
    ('77889900', 'Diego', 'Mendoza', '1992-03-22', 'MASCULINO', 'Av. Brasil 654', '987123456', 'diego.mendoza@mail.com', 'INACTIVO'),
    ('44556677', 'Ana', 'Rojas', '1999-09-09', 'FEMENINO', 'Jr. Tacna 741', '976987654', 'ana.rojas@mail.com', 'ACTIVO');

-- Historias clínicas
INSERT INTO historia_clinica (id_paciente, observaciones)
VALUES
    (1, 'Paciente con alergias leves y antecedentes respiratorios.'),
    (2, 'Paciente con antecedentes quirúrgicos.'),
    (3, 'Paciente hipertenso, en tratamiento médico.'),
    (4, 'Paciente con antecedentes familiares de diabetes.'),
    (5, 'Paciente con historial de asma.'),
    (6, 'Paciente embarazada, controles regulares.'),
    (7, 'Paciente con fractura previa en la pierna derecha.'),
    (8, 'Paciente con episodios de migraña recurrente.');

-- Antecedentes médicos
INSERT INTO antecedente_medico (id_historia, tipo, descripcion)
VALUES
    (1, 'ALERGIAS', 'Alergia al polen y al polvo.'),
    (1, 'ENFERMEDADES_PREVIAS', 'Bronquitis leve durante la infancia.'),
    (2, 'CIRUGIAS', 'Apendicectomía realizada en 2015.'),
    (3, 'ENFERMEDADES_PREVIAS', 'Hipertensión diagnosticada en 2020.'),
    (4, 'ENFERMEDADES_PREVIAS', 'Diabetes en familiares directos.'),
    (5, 'ENFERMEDADES_PREVIAS', 'Asma leve desde la adolescencia.'),
    (6, 'ENFERMEDADES_PREVIAS', 'Embarazo de 20 semanas, controles normales.'),
    (7, 'CIRUGIAS', 'Fractura de tibia derecha en 2018.'),
    (8, 'ENFERMEDADES_PREVIAS', 'Migraña crónica desde los 18 años.');
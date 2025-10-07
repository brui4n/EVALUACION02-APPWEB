-- ===========================
--  SCRIPT DE DATOS DE PRUEBA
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

-- Contraseña: 123456 (encriptada con BCrypt)
INSERT INTO recepcionista (nombre, email, password)
VALUES ('Recepcionista Principal', 'recepcionista@eva.com', '$2a$10$R6qv9b0HNRJvYyQphAfja.1ib3z2ABLKY01cIxAZkT3vm.3W6jliC');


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

INSERT INTO paciente (dni, nombres, apellidos, fecha_nacimiento, sexo, direccion, telefono, correo, estado)
VALUES
    ('12345678', 'Juan', 'Pérez', '1995-06-10', 'MASCULINO', 'Av. Los Olivos 123', '987654321', 'juan.perez@mail.com', 'ACTIVO'),
    ('87654321', 'María', 'Gómez', '1998-11-22', 'FEMENINO', 'Jr. Lima 456', '976543210', 'maria.gomez@mail.com', 'ACTIVO');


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

INSERT INTO historia_clinica (id_paciente, observaciones)
VALUES
    (1, 'Paciente con alergias leves y antecedentes respiratorios.'),
    (2, 'Paciente con antecedentes quirúrgicos.');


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

INSERT INTO antecedente_medico (id_historia, tipo, descripcion)
VALUES
    (1, 'ALERGIAS', 'Alergia al polen y al polvo.'),
    (1, 'ENFERMEDADES_PREVIAS', 'Bronquitis leve durante la infancia.'),
    (2, 'CIRUGIAS', 'Apendicectomía realizada en 2015.');


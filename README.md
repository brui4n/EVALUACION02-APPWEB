# Proyecto EVA2 - Sistema de Gestión de Pacientes

Este proyecto corresponde a la **Evaluación 2** del curso de Desarrollo de Aplicaciones con Spring Boot.  
Implementa un sistema básico de gestión de pacientes, antecedentes médicos e historias clínicas, con autenticación para recepcionistas.

---

## 🚀 Tecnologías utilizadas

- Java 21
- Spring Boot 3
- Spring Data JPA
- Thymeleaf
- MySQL
- Bootstrap 5

---

## 📁 Estructura del proyecto <br>
•	controllers/ → Controladores web <br>
•	model/entities/ → Entidades JPA <br>
•	model/daos/ → Repositorios <br>
•	services/ → Lógica de negocio <br>
•	templates/ → Vistas Thymeleaf <br>
•	config/ → Configuración de sesión e interceptores <br>

## ⚙️ Configuración del proyecto

### 1️⃣ Clonar el repositorio
```bash
git clone https://github.com/brui4n/EVALUACION02-APPWEB
```

### #️⃣ Configurar la base de datos

El archivo application.properties (ubicado en src/main/resources/) contiene la configuración de conexión a la base de datos y el puerto del servidor.

Por defecto, el proyecto usa:

```bash
spring.datasource.url=jdbc:mysql://localhost:3306/eva2
spring.datasource.username=root
spring.datasource.password=
server.port=8085
```

Para la creacion de la base de datos se ejecuta
```bash
CREATE DATABASE hospital;
```
### 3️⃣ Ejecutar el proyecto
Luego, abre tu navegador en
👉 http://localhost:8085/ y le saldra la vista del login, tambien podra registrarse con un correo ficticio

### DATOS DE PRUEBA PARA LA BASE DE DATOS
Se le esta dejando un archivo datos-prueba.sql en el repositorio para que pueda ejecutarlo y tener listo datos para solo probar la pagina
#### NO EJECUTARLO SI TIENE ACTIVDAO  ESTO EN application.properties:

```bash
spring.jpa.hibernate.ddl-auto=create <---- 
```
### En ese caso solo ejecutar las inserciones de datos de prueba
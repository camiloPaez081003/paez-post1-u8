# Gestión de Estudiantes - Aplicación Web Spring Boot

Este proyecto es una aplicación web desarrollada en Java con Spring Boot que permite gestionar estudiantes en un sistema académico. Implementa el patrón MVC (Model-View-Controller) y se conecta a una base de datos MySQL.

---

## 📂 Estructura del Proyecto

- `src/main/java/com/paez/...` → Clases Java: Controller, Service, Repository, Model
- `src/main/resources` → Configuraciones y plantillas HTML
- `screenshots` → Capturas de pantalla de la aplicación funcionando

---

## 🔹 Funcionalidades

- **Listado de Estudiantes**: Visualiza todos los estudiantes registrados
- **Crear Estudiante**: Permite agregar un nuevo estudiante
- **Eliminar Estudiante**: Permite eliminar un estudiante existente
- **Confirmación de Eliminación**: Muestra un mensaje antes de eliminar
- **Validación de Campos**: Los formularios validan campos requeridos

---

## 📸 Capturas de Pantalla

### 1. Lista de Estudiantes

![Lista de estudiantes](screenshots/1_lista.png)

Muestra todos los estudiantes registrados y las acciones disponibles (Editar, Eliminar).

---

### 2. Crear Estudiante

![Formulario para crear estudiante](screenshots/2_crear_estudiante.png)

Formulario para ingresar los datos de un nuevo estudiante y guardarlo en la base de datos.

---

### 3. Confirmar Eliminación

![Confirmación de eliminación](screenshots/3_confirmar_eliminar.png)

Pantalla de confirmación antes de eliminar un estudiante del sistema.

---

## ⚙️ Configuración del Proyecto

- Base de datos: MySQL
- Puerto: 3306
- Usuario: `camilo`
- Contraseña: `camilo08`
- Spring Boot 3.x
- Dependencias: Spring Web, Spring Data JPA, Thymeleaf, MySQL Connector

---

## ✅ Notas

- Asegúrate de tener MySQL en ejecución antes de arrancar la aplicación.
- Ejecuta `PaezPost1U8Application` para iniciar la aplicación en tu entorno local.
- Las imágenes se muestran directamente desde la carpeta `screenshots`, no es necesario subirlas a otra parte.

---

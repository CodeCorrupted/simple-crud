# 🏋️‍♂️ ZonaFit Web - Sistema de Gestión de Gimnasio

Aplicación web FULL STACK para la gestión de clientes de un gimnasio (CRUD completo: 
Altas, Bajas, Modificaciones y Lecturas). El proyecto implementa una arquitectura multicapa 
desacoplada y se encuentra desplegado sobre infraestructura en la nube (GCP) utilizando un 
esquema de red VPC privada con proxy inverso.

> 🇬🇧 **English Version / Versión en Inglés:** Ver [README.md](README.md).

*Si necesitas el enlace del proyecto, por favor, pídemelo! (hasta el 23/10/2026, que es cuando
se acaba mis créditos en GCP, de la cuenta gratuita)*

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 21
* **Framework Backend:** Spring Boot 3.1.2
* **Persistencia / ORM:** Spring Data JPA + Hibernate ORM
* **Frontend / UI:** Jakarta Server Faces (JSF) / Mojarra 4.0 + PrimeFaces 13.0
* **Base de Datos:** MariaDB 11.x
* **Gestor de Dependencias:** Maven
* **Servidor Web / Proxy:** Nginx (Reverse Proxy) + Apache Tomcat (Embebido)
* **Infraestructura Cloud:** Google Cloud Platform (GCP VPC, Compute Engine)
* **Contenedores:** Docker / Docker Compose (Entorno de desarrollo efímero)

---

## 📐 Arquitectura del Sistema e Infraestructura Cloud

El sistema utiliza una arquitectura **MVVM / MVC** bien delimitada y un despliegue en la nube 
diseñado bajo mejores prácticas de seguridad de red:

```
            [ Cliente Web / Navegador ]
                          │
                          ▼ (HTTP - Puerto 80)
            ┌───────────────────────────┐
            │   Nginx (Reverse Proxy)   │  ◄── Subred Pública (10.0.1.0/24)
            └─────────────┬─────────────┘
                          │ (Proxy Pass - Localhost:8080)
                          ▼
            ┌───────────────────────────┐
            │  Spring Boot / JSF App    │  ◄── VM: web-server
            └─────────────┬─────────────┘
                          │
                          ▼ (TCP - Puerto 3306 - Regla de Firewall Interna)
            ┌───────────────────────────┐
            │     MariaDB Database      │  ◄── VM: db-server
            └───────────────────────────┘     Subred Privada (10.0.2.0/24)
```

**Seguridad de Red en GCP:** La base de datos se encuentra aislada en una subred privada 
(`private-net`), aceptando únicamente conexiones entrantes por el puerto `3306` desde la 
subred pública (`public-net`) donde reside la aplicación web.

---

## 🚀 Características y Funcionalidades

* **Lista de Clientes:** Visualización dinámica con componentes de PrimeFaces.
* **Registro de Clientes:** Formulario para alta de nuevos miembros con validación de datos.
* **Edición y Actualización:** Modificación de información de clientes existentes en tiempo real.
* **Eliminación:** Borrado de registros directamente desde la interfaz web.
* **Manejo de Variables de Entorno:** Separación estricta de credenciales de producción mediante archivos `.env` y variables de sistema.

---

## ⚙️ Configuración y Ejecución Local

### Prerrequisitos
* **Java JDK 21** o superior.
* **Apache Maven 3.8+**.
* **Docker & Docker Compose** (Recomendado para una rápida configuración de la base de datos) O una instalación local de **MariaDB**.

### Opción A: Configuración Rápida de Desarrollo con Docker (Recomendado)

Puedes levantar rápidamente un **contenedor efímero de MariaDB** precargado con datos de prueba utilizando Docker Compose.

> ⚠️ **Nota sobre la Persistencia de Datos:** Esta configuración de contenedor está diseñada específicamente para **pruebas locales y desarrollo**. Monta el archivo `script/init.sql` para inicializar el esquema y los registros de prueba al arrancar, pero **los datos no son persistentes** (no hay un volumen mapeado a `/var/lib/mysql`). Al detener el contenedor, la base de datos volverá a su estado inicial.

1. **Iniciar el Contenedor de la Base de Datos:**
   ```bash
   docker compose up -d
   ```
   *Esto iniciará un contenedor de MariaDB en el puerto 3306 con la base de datos `zona_fit_db`, el usuario `usuario_web` y 
   los datos semilla iniciales.*

2. Configurar las Propiedades de la Aplicación:
   Asegúrate de que `src/main/resources/application.properties` coincida con las credenciales del entorno Docker:

   ```Properties
   spring.datasource.url=jdbc:mariadb://localhost:3306/zona_fit_db
   spring.datasource.username=usuario_web
   spring.datasource.password=1234
   ```
   
3. Compilar y Ejecutar:
   ```bash
   mvn clean package
   java -jar target/zona_fit-0.0.1-SNAPSHOT.jar
   ```
   
4. Acceso a la Aplicación:
   Abre tu navegador en `http://localhost:8080` (serás redirigido automáticamente a `/index.xhtml`).

### Opción B: Configuración Manual Local (Sin Docker)

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/CodeCorrupted/simple-crud.git
   cd simple-crud
   ```
2. **Configurar la base de datos:**
  Crea la base de datos localmente:

  ```SQL
  CREATE DATABASE zona_fit_db;
  ```

3. **Configurar las variables de entorno / propiedades:**
  Modifica `src/main/resources/application.properties` con las credenciales de tu base de datos local:

  ```Properties
  spring.datasource.url=jdbc:mariadb://localhost:3306/zona_fit_db
  spring.datasource.username=tu_usuario
  spring.datasource.password=tu_contraseña
  ```

4. **Compilar y Ejecutar:**
  ```Bash
  mvn clean package
  java -jar target/zona_fit-0.0.1-SNAPSHOT.jar
  ```

5. **Acceso:**
   Abre tu navegador en `http://localhost:8080` (serás redirigido automáticamente a
   `/index.xhtml`).

👤 Autor
Iván Gómez - *Desarrollador Java & Administración de Sistemas Linux*

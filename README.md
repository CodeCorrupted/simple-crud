# 🏋️‍♂️ ZonaFit Web - Gym Management System

A FULL STACK web application for managing gym members (Complete CRUD: Create, Read, Update, and Delete operations). The project implements a decoupled multi-layer architecture and is deployed on cloud infrastructure (GCP) using a private VPC network setup with a reverse proxy.

> 🇪🇸 **Spanish Version / Versión en Español:** See [README-ES.md](README-ES.md).

*If you need a live demo link, please request it! (Available until 10/23/2026, when the GCP free tier credits expire).*

---

## 🛠️ Tech Stack

* **Language:** Java 21
* **Backend Framework:** Spring Boot 3.1.2
* **Persistence / ORM:** Spring Data JPA + Hibernate ORM
* **Frontend / UI:** Jakarta Server Faces (JSF) / Mojarra 4.0 + PrimeFaces 13.0
* **Database:** MariaDB 11.x
* **Build Tool:** Apache Maven
* **Web Server / Proxy:** Nginx (Reverse Proxy) + Apache Tomcat (Embedded)
* **Cloud Infrastructure:** Google Cloud Platform (GCP VPC, Compute Engine)

---

## 📐 System Architecture & Cloud Infrastructure

The application follows a clean **MVC** pattern deployed on cloud infrastructure designed with network security best practices:

```
            [ Web Client / Browser ]
                         │
                         ▼ (HTTP - Port 80)
           ┌───────────────────────────┐
           │   Nginx (Reverse Proxy)   │  ◄── Public Subnet (10.0.1.0/24)
           └─────────────┬─────────────┘
                         │ (Proxy Pass - Localhost:8080)
                         ▼
           ┌───────────────────────────┐
           │  Spring Boot / JSF App    │  ◄── VM: web-server
           └─────────────┬─────────────┘
                         │
                         ▼ (TCP - Port 3306 - Internal Firewall Rule)
           ┌───────────────────────────┐
           │     MariaDB Database      │  ◄── VM: db-server
           └───────────────────────────┘     Private Subnet (10.0.2.0/24)
```

**Network Security in GCP:** The database instance is isolated within a private subnet (`private-net`), strictly accepting incoming traffic on port `3306` only from the public subnet (`public-net`) housing the web application server.

---

## 🚀 Key Features

* **Member Directory:** Dynamic visualization powered by PrimeFaces UI components.
* **Member Registration:** Input form for new user onboarding with data validation.
* **Real-time Updates:** Edit and update existing member information seamlessly.
* **Deletion:** Remove records directly via the web interface.
* **Environment Variable Management:** Strict separation of production credentials using `.env` files and system variables.

---

## ⚙️ Local Setup & Execution

### Prerequisites
* **Java JDK 21** or higher.
* **Apache Maven 3.8+**.
* Local **MariaDB** instance.

### Installation & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/CodeCorrupted/simple-crud.git
   cd simple-crud
   ```

2. **Configure the Database:**
   Create the database locally:
  ```SQL
  CREATE DATABASE zona_fit_db;
  ```

3. **Configure Environment / Application Properties:**
  Update `src/main/resources/application.properties` with your local database credentials:

  ```Properties
  spring.datasource.url=jdbc:mariadb://localhost:3306/zona_fit_db
  spring.datasource.username=your_username
  spring.datasource.password=your_password
  ```

4. **Build and Run:**

  ```Bash
  mvn clean package
  java -jar target/zona_fit-0.0.1-SNAPSHOT.jar
  ```

5. **Access the Application:**
  Open your browser and navigate to `http://localhost:8080` (you will be redirected automatically to
  `/index.xhtml`).

👤 Author
Iván Gómez - *Java Developer & Linux Systems Administrator*

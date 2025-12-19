# DriveNow - Enterprise Car Rental System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JSP](https://img.shields.io/badge/JSP-Servlet-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-563D7C?style=for-the-badge&logo=bootstrap&logoColor=white)

## 📌 Project Overview
**DriveNow** is a B2C web-based car rental platform built using **Java Enterprise** technologies. 
This project demonstrates a rigorous implementation of the **MVC (Model-View-Controller)** architectural pattern without relying on heavy frameworks like Spring, showcasing a deep understanding of core Servlet/JSP lifecycles, JDBC transaction management, and layered architecture.

## 🚀 Key Features
*   **User Authentication:** Secure Registration, Login, and Session Management.
*   **Car Catalog:** Dynamic fleet browsing with real-time availability checks.
*   **Booking Engine:** Date selection logic with automated price calculation.
*   **Payment Gateway Simulation:** Integrated mock payment flow that updates rental status transactionally.
*   **User Dashboard:** "My Rentals" history view with live status tracking.

## 🏗️ Architecture
The application follows a strict **Layered Architecture** to ensure separation of concerns:

```text
[Browser] 
   │ HTTP Request
   ▼
[Controller Layer] (Servlets)
   │ Dispatches DTOs
   ▼
[Service Layer] (Business Logic)
   │ Transaction Boundaries
   ▼
[DAO Layer] (Data Access)
   │ JDBC / SQL
   ▼
[Database] (MySQL)
```

### Technical Highlights
*   **Design Patterns:** Singleton (Services), Factory (DAO), DTO (Data Transfer).
*   **Database:** Oracle-style SQL schema adapted for MySQL with strict foreign key constraints.
*   **Security:** Prepared Statements to prevent SQL Injection.
*   **Frontend:** Responsive UI using Bootstrap 5 and JSTL (No Scriptlets).

## 🛠️ Technology Stack
*   **Backend:** Java 8+, Servlets 4.0, JDBC.
*   **Frontend:** JSP 2.3, JSTL 1.2, Bootstrap 5.3, CSS3.
*   **Database:** MySQL 8.0.
*   **Build Tool:** Maven.
*   **Server:** Jetty / Apache Tomcat 9.

## ⚙️ Setup & Installation

### Prerequisites
*   Java JDK 8 or higher.
*   Maven 3+.
*   MySQL Server.

### Steps
1.  **Clone the Repository**
    ```bash
    git clone https://github.com/yourusername/drive-now.git
    cd drive-now
    ```

2.  **Database Configuration**
    *   Create a database named `rental_db`.
    *   Update `src/main/java/com/rentalsystem/util/DBConnection.java` with your MySQL credentials.
    *   Run the migration script located at:
        ```
        src/main/resources/schema.sql
        ```
    *   *Alternative:* Run the included seeder utility:
        ```bash
        mvn compile exec:java -Dexec.mainClass="com.rentalsystem.util.DatabaseSeeder"
        ```

3.  **Run the Application**
    ```bash
    mvn jetty:run
    ```

4.  **Access**
    Open browser at: [http://localhost:8081/](http://localhost:8081/)

## 📸 Screenshots
*(Add screenshots of your Home Page, Car List, and Booking Page here)*

## 👨‍💻 Author
**[Your Name]**  
*Aspiring Java Enterprise Engineer*  

---
*Built as a portfolio project to demonstrate proficiency in Core Java Web Technologies.*

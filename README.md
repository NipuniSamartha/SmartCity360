# 🏙️ SmartCity360 – Municipal Management Platform

### A Smart City Management System powered by Java 17, Jakarta EE 10 and Object-Oriented Design Patterns

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" alt="Java 17">
  <img src="https://img.shields.io/badge/Jakarta%20EE-10-blue" alt="Jakarta EE 10">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" alt="Maven">
  <img src="https://img.shields.io/badge/Payara-6-3B8C6E" alt="Payara 6">
  <img src="https://img.shields.io/badge/JUnit-5-green?logo=junit5" alt="JUnit 5">
  <img src="https://img.shields.io/badge/License-Academic%20Project-lightgrey" alt="Academic Project">
</p>

<p align="center">
  <b>JIAT – Object Oriented Design Patterns II Final Assessment</b><br>
  JIAT/OODP II/EX/01<br>
  UrbanTech Solutions
</p>

---

## 📌 Table of Contents

- [Project Overview](#-project-overview)
- [Key Features](#-key-features)
- [Design Patterns](#-design-patterns-implemented)
- [Technology Stack](#-technology-stack)
- [System Architecture](#-system-architecture)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Building and Testing](#-building-and-testing)
- [Deployment](#-deployment)
- [Application Modules](#-application-modules)
- [Documentation](#-documentation)
- [Screenshots](#-screenshots)
- [Project Information](#-project-information)

---

## 🌆 Project Overview

**SmartCity360** is a web-based municipal management platform designed to demonstrate how modern software engineering principles and Object-Oriented Design Patterns can be applied to smart city infrastructure and public service management.

The system provides a centralized platform for managing:

- Energy grid telemetry and secure data streams.
- Hierarchical smart city zones and infrastructure.
- Citizen complaints and incident escalation.
- Smart streetlight fleets and resource optimization.
- Municipal policies through a custom Domain-Specific Language (DSL).

This project was developed for the JIAT Object Oriented Design Patterns II Final Assessment and addresses all six assessment sections (Parts A–F).

## ✨ Key Features

| Module | Description |
|---|---|
| Executive Dashboard | Centralized city monitoring, KPIs and system overview |
| Security Stream | Authentication, encryption and compression of telemetry data |
| Smart Zone Management | Hierarchical city, district, street and building administration |
| Complaint Management | Severity-based complaint handling and escalation |
| Streetlight Management | Shared streetlight models and fleet optimization |
| Policy Management | Custom DSL parsing and municipal policy evaluation |

### Highlights

- Responsive web-based user interface.
- MVC-based application structure.
- Thread-safe in-memory data repositories.
- Dynamic operations and realistic sample data.
- Interactive policy evaluation.
- Unit testing with JUnit 5.
- UML diagrams and academic documentation.

## 🧩 Design Patterns Implemented

The application demonstrates five major Object-Oriented Design Patterns.

### 1. Decorator Pattern – Secure Data Streams

**Assessment Part A**

Implements dynamically configurable security layers around energy telemetry streams.

- HMAC-SHA256 authentication.
- AES-128/CBC encryption.
- GZIP compression.
- Reversible data processing pipeline.

### 2. Composite Pattern – Smart City Zones

**Assessment Part B**

Represents the hierarchical structure of a smart city.

```text
City
 └── District
      └── Street
           └── Building
```

Supports uniform operations such as:

- Shutdown power.
- Restore power.
- Report energy consumption.

### 3. Chain of Responsibility – Complaint Escalation

**Assessment Part C**

Processes citizen complaints through a hierarchical escalation chain.

```text
Local Staff
    ↓
Supervisor
    ↓
City Manager
    ↓
Emergency Director
```

Escalation is determined by complaint severity, with an auditable processing history.

### 4. Flyweight Pattern – Smart Streetlights

**Assessment Part D**

Reduces memory overhead by sharing intrinsic streetlight specifications across multiple streetlight instances.

- Shared flyweight objects.
- Lightweight extrinsic state.
- District-level batch operations.
- Memory scalability benchmarking.

The project benchmark reports approximately 42%–53% measured live JVM heap savings under its tested conditions.

### 5. Interpreter Pattern – Municipal Policy DSL

**Assessment Part E**

Provides a custom language for interpreting municipal policies.

Example:

```text
airQualityAqi > 120 OR
(zone == 'DOWNTOWN' AND hour BETWEEN 7 AND 9)
```

Includes:

- Expression parsing.
- Abstract Syntax Tree (AST).
- Boolean operators.
- Comparison expressions.
- Time-range evaluation.
- Dynamic policy evaluation.

---

## 🛠️ Technology Stack

| Technology | Version / Usage |
|---|---|
| Java | 17 |
| Jakarta EE | 10 |
| Servlet API | 6.0.0 |
| JSP API | 3.1.1 |
| JSTL | 3.0 |
| Apache Maven | 3.8+ |
| Payara Server | 6 |
| HTML5 | Frontend |
| CSS3 | Styling |
| JavaScript | ES6+ |
| Bootstrap | 5.3 |
| Gson | 2.10.1 |
| JUnit Jupiter | 5.10.2 |
| Persistence | Thread-safe in-memory repositories |

**Development Tools:** IntelliJ IDEA, Apache NetBeans and Eclipse.

---

## 🏗️ System Architecture

SmartCity360 follows a layered MVC-oriented architecture.

```text
          Web Browser
               |
               v
       JSP / HTML / CSS / JS
               |
               v
       Jakarta Servlet Layer
          (Controllers)
               |
               v
        Business Service Layer
               |
               v
       Design Pattern Layer
               |
               v
       Repository Layer
               |
               v
       In-Memory Data Storage
```

### Main Application Packages

- `context` – Application context and dependency management.
- `controller` – Jakarta Servlet controllers.
- `model` – Domain entities and data transfer objects.
- `pattern` – Five design pattern implementations.
- `repository` – In-memory data repositories.
- `service` – Business logic and application services.

---

## 📁 Project Structure

```text
SmartCity360_OODP_II_Project/
│
├── pom.xml
├── README.md
├── ACADEMIC_PROJECT_REPORT.md
├── ACADEMIC_PROJECT_REPORT.html
├── SmartCity360_Academic_Report.pdf
├── VIVA_PRESENTATION_AND_VIDEO_SCRIPT.md
│
├── docs/
│   └── uml/
│       ├── system_architecture.mmd
│       ├── pattern_a_decorator.mmd
│       ├── pattern_b_composite.mmd
│       ├── pattern_c_chain_of_responsibility.mmd
│       ├── pattern_d_flyweight.mmd
│       └── pattern_e_interpreter.mmd
│
└── src/
    ├── main/
    │   ├── java/com/smartcity/
    │   │   ├── context/
    │   │   ├── controller/
    │   │   ├── model/
    │   │   ├── pattern/
    │   │   ├── repository/
    │   │   └── service/
    │   │
    │   └── webapp/
    │       ├── assets/
    │       └── WEB-INF/
    │           └── views/
    │
    └── test/
        └── java/com/smartcity/test/
```

---

## 🚀 Getting Started

### Prerequisites

Install the following software:

1. Java Development Kit (JDK) 17.
2. Apache Maven 3.8 or later.
3. Payara Server 6.
4. IntelliJ IDEA, NetBeans or another Java IDE.
5. Git.

### Clone the Repository

```bash
git clone https://github.com/NipuniSamartha/SmartCity360.git
```

### Navigate to the Project

```bash
cd SmartCity360
```

### Build the Application

```bash
mvn clean package
```

The generated WAR file will be available at:

```text
target/SmartCity360.war
```

**Note:** The application uses in-memory repositories and does not require MySQL or another external database.

---

## 🧪 Building and Testing

Run the following commands from the project root directory.

**Compile:**

```bash
mvn clean compile
```

**Run Unit Tests:**

```bash
mvn test
```

**Build the Deployable WAR:**

```bash
mvn clean package
```

JUnit tests cover the five implemented design patterns.

---

## 🌐 Deployment

### Deploy using Payara Server 6

Start the Payara domain:

```bash
asadmin start-domain domain1
```

Deploy the application:

```bash
asadmin deploy --contextroot /SmartCity360 target/SmartCity360.war
```

Open the application:

```text
http://localhost:8080/SmartCity360/
```

### Supported Environment

- Java 17.
- Jakarta EE 10.
- Payara Server 6.

---

## 🖥️ Application Modules

| Module | Application URL |
|---|---|
| Executive Dashboard | `/SmartCity360/` |
| Security Stream | `/SmartCity360/security-stream` |
| Smart Zone Hierarchy | `/SmartCity360/zone-hierarchy` |
| Complaint Management | `/SmartCity360/complaints` |
| Streetlight Management | `/SmartCity360/streetlights` |
| Municipal Policy Engine | `/SmartCity360/policies` |
| Demo Data Reset | `/SmartCity360/reset-demo-data` |

---

## 📚 Documentation

Additional project documentation is available in this repository.

| Document | Description |
|---|---|
| [Academic Project Report](ACADEMIC_PROJECT_REPORT.md) | Complete academic report |
| [PDF Academic Report](SmartCity360_Academic_Report.pdf) | PDF report |
| [HTML Academic Report](ACADEMIC_PROJECT_REPORT.html) | HTML report |
| [VIVA & Video Script](VIVA_PRESENTATION_AND_VIDEO_SCRIPT.md) | Presentation and demonstration guide |
| [UML Diagrams](docs/uml/) | System and design pattern diagrams |

---

## 📸 Screenshots

Application screenshots will be added here as the portfolio gallery is prepared.

Planned screenshots:

- Executive Dashboard
- Security Stream Workbench
- Smart Zone Hierarchy
- Complaint Escalation
- Streetlight Fleet Management
- Municipal Policy DSL Playground

---

## 👨‍💻 Project Information

**Project:** SmartCity360 – Municipal Management Platform

**Institution:** Java Institute for Advanced Technology (JIAT)

**Assessment:** Object Oriented Design Patterns II

**Assessment Code:** JIAT/OODP II/EX/01

**GitHub:** [NipuniSamartha](https://github.com/NipuniSamartha)

**Repository:** [SmartCity360](https://github.com/NipuniSamartha/SmartCity360)

---

<p align="center">
  <b>SmartCity360 – Building Smarter Cities Through Software Engineering.</b>
</p>

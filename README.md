# SmartCity360 - Municipal Management Platform
### JIAT Object Oriented Design Patterns II Final Assessment (JIAT/OODP II/EX/01)
**UrbanTech Solutions &bull; Java Institute for Advanced Technology**

---

## 1. Project Overview

**SmartCity360** is an enterprise-grade digital smart city management platform developed to manage municipal infrastructure, devices, public services, and resident interactions. The system integrates energy grid telemetry monitoring, hierarchical smart zone administration, citizen incident escalation, smart streetlight fleet optimization, and municipal policy enforcement through a Domain-Specific Language (DSL).

This project fulfills all compulsory requirements for **Parts A, B, C, D, E, and F** of the JIAT Object Oriented Design Patterns II Final Assessment:

| Assessment Part | Municipal Domain Requirement | Design Pattern Implemented | Key Benefit |
| :--- | :--- | :--- | :--- |
| **Part A** | Dynamic Security Wrappers for Data Streams | **Decorator Pattern** | Composable authentication (HMAC-SHA256), encryption (AES-128/CBC), and compression (GZIP) without altering core telemetry stream logic. |
| **Part B** | Hierarchical Structure of Smart Zones | **Composite Pattern** | Uniform execution of operations (`shutdownPower`, `restorePower`, `reportEnergyUsageKw`) identically across City &rarr; District &rarr; Street &rarr; Building. |
| **Part C** | Escalation of Citizen Complaints | **Chain of Responsibility** | Decoupled request dispatching through an escalation hierarchy based on severity (Local Staff &rarr; Supervisor &rarr; City Manager &rarr; Emergency Director) with complete audit trail traceability. |
| **Part D** | Efficient Management of Smart Streetlights | **Flyweight Pattern** | Shared intrinsic luminaire specifications + lightweight extrinsic telemetry/coordinates, yielding **42%–53% measured live JVM heap savings (85.4% theoretical per-instance footprint reduction)** across 50,000+ units. |
| **Part E** | Interpreting City Policies Defined in DSL | **Interpreter Pattern** | Dynamic parsing and evaluation of municipal bylaws (noise limits, delivery windows, congestion tariffs, speed zones) via an Abstract Syntax Tree (AST). |
| **Part F** | Demonstration, VIVA, and Documentation | **Full Enterprise Web App** | Professional responsive UI, in-memory repositories with realistic data, comprehensive test suite, UML diagrams, academic report, and 10–15 min video script. |

---

## 2. Technology Stack & Prerequisites

- **Language:** Java 17 (LTS)
- **Build Tool:** Apache Maven 3.8+
- **Enterprise Platform:** Jakarta EE 10 (Servlet 6.0, JSP 3.1, JSTL 3.0)
- **Deployment Server Target:** Payara Server 6 (Jakarta EE 10 verified target)
- **IDE Compatibility:** IntelliJ IDEA 2023+, Eclipse, Apache NetBeans 18+
- **Frontend / Styling:** HTML5, CSS3, JavaScript (ES6+), Bootstrap 5.3 (CDN), FontAwesome 6 (CDN)
- **Testing Framework:** JUnit 5.10.2 (Jupiter)
- **Persistence:** High-performance, thread-safe in-memory repositories (`ConcurrentHashMap`, `CopyOnWriteArrayList`) with zero external database configuration required.

---

## 3. Project Directory Structure

```
SmartCity360_OODP_II_Project/
├── pom.xml                                  <- Maven Project Object Model (Java 17, Jakarta EE 10)
├── README.md                                <- Project guide, setup instructions, & troubleshooting
├── ACADEMIC_PROJECT_REPORT.md               <- Comprehensive JIAT Academic Report (Parts A - F)
├── VIVA_PRESENTATION_AND_VIDEO_SCRIPT.md    <- 10-15 minute recorded demo video script
├── docs/
│   └── uml/                                 <- Mermaid UML source files
│       ├── system_architecture.mmd          <- System layered architecture
│       ├── pattern_a_decorator.mmd          <- Decorator Pattern class diagram
│       ├── pattern_b_composite.mmd          <- Composite Pattern class diagram
│       ├── pattern_c_chain_of_responsibility.mmd <- Chain of Resp. class diagram
│       ├── pattern_d_flyweight.mmd          <- Flyweight Pattern class diagram
│       └── pattern_e_interpreter.mmd        <- Interpreter Pattern class diagram
└── src/
    ├── main/
    │   ├── java/com/smartcity/
    │   │   ├── context/                     <- AppContext singleton & dependency container
    │   │   │   └── AppContext.java
    │   │   ├── controller/                  <- Jakarta Servlets (MVC Controllers)
    │   │   │   ├── DashboardServlet.java
    │   │   │   ├── SecurityStreamServlet.java
    │   │   │   ├── ZoneHierarchyServlet.java
    │   │   │   ├── ComplaintServlet.java
    │   │   │   ├── StreetlightServlet.java
    │   │   │   ├── PolicyServlet.java
    │   │   │   └── DemoDataResetServlet.java
    │   │   ├── model/                       <- Domain entities & DTOs
    │   │   │   ├── EnergyPayload.java
    │   │   │   ├── StreamProcessingResult.java
    │   │   │   ├── ZoneType.java
    │   │   │   ├── ZoneMetrics.java
    │   │   │   ├── ComplaintSeverity.java
    │   │   │   ├── ComplaintStatus.java
    │   │   │   ├── EscalationLogEntry.java
    │   │   │   ├── Complaint.java
    │   │   │   ├── LightStatus.java
    │   │   │   ├── StreetlightModelConfig.java
    │   │   │   ├── StreetlightRecord.java
    │   │   │   ├── PolicyRule.java
    │   │   │   └── PolicyEvaluationResult.java
    │   │   ├── pattern/
    │   │   │   ├── decorator/               <- Part A: Decorator Pattern
    │   │   │   │   ├── DataStream.java
    │   │   │   │   ├── EnergyMeterDataStream.java
    │   │   │   │   ├── DataStreamSecurityDecorator.java
    │   │   │   │   ├── AuthenticationDecorator.java
    │   │   │   │   ├── EncryptionDecorator.java
    │   │   │   │   ├── CompressionDecorator.java
    │   │   │   │   └── StreamPipelineBuilder.java
    │   │   │   ├── composite/               <- Part B: Composite Pattern
    │   │   │   │   ├── ZoneComponent.java
    │   │   │   │   ├── BuildingZone.java
    │   │   │   │   ├── ZoneComposite.java
    │   │   │   │   ├── CityZone.java
    │   │   │   │   ├── DistrictZone.java
    │   │   │   │   └── StreetZone.java
    │   │   │   ├── cor/                     <- Part C: Chain of Responsibility
    │   │   │   │   ├── ComplaintHandler.java
    │   │   │   │   ├── LocalStaffHandler.java
    │   │   │   │   ├── SupervisorHandler.java
    │   │   │   │   ├── CityManagerHandler.java
    │   │   │   │   ├── EmergencyDirectorHandler.java
    │   │   │   │   └── EscalationChainFactory.java
    │   │   │   ├── flyweight/               <- Part D: Flyweight Pattern
    │   │   │   │   ├── StreetlightType.java
    │   │   │   │   ├── StreetlightTypeFactory.java
    │   │   │   │   ├── StreetlightContext.java
    │   │   │   │   └── StreetlightFlyweightBenchmark.java
    │   │   │   └── interpreter/             <- Part E: Interpreter Pattern
    │   │   │       ├── PolicyContext.java
    │   │   │       ├── Expression.java
    │   │   │       ├── ComparisonExpression.java
    │   │   │       ├── TimeRangeExpression.java
    │   │   │       ├── BooleanLiteralExpression.java
    │   │   │       ├── AndExpression.java
    │   │   │       ├── OrExpression.java
    │   │   │       ├── NotExpression.java
    │   │   │       └── PolicyDslParser.java
    │   │   ├── repository/                  <- In-Memory Repositories
    │   │   │   ├── EnergyRepository.java
    │   │   │   ├── ZoneRepository.java
    │   │   │   ├── ComplaintRepository.java
    │   │   │   ├── StreetlightRepository.java
    │   │   │   └── PolicyRepository.java
    │   │   └── service/                     <- Business Service Layer
    │   │       ├── EnergySecurityService.java
    │   │       ├── ZoneHierarchyService.java
    │   │       ├── ComplaintEscalationService.java
    │   │       ├── StreetlightFleetService.java
    │   │       ├── PolicyInterpreterService.java
    │   │       └── DashboardService.java
    │   └── webapp/
    │       ├── assets/
    │       │   ├── css/smartcity.css
    │       │   └── js/smartcity.js
    │       └── WEB-INF/
    │           ├── web.xml                  <- Deployment Descriptor (Jakarta EE 10)
    │           └── views/
    │               ├── common/
    │               │   ├── header.jsp
    │               │   ├── navbar.jsp
    │               │   ├── alerts.jsp
    │               │   └── footer.jsp
    │               ├── dashboard.jsp
    │               ├── security-stream.jsp
    │               ├── zone-hierarchy.jsp
    │               ├── complaints.jsp
    │               ├── streetlights.jsp
    │               └── policies.jsp
    └── test/java/com/smartcity/test/        <- JUnit 5 Test Suite
        ├── DecoratorPatternTest.java
        ├── CompositePatternTest.java
        ├── ChainOfResponsibilityTest.java
        ├── FlyweightPatternTest.java
        └── InterpreterPatternTest.java
```

---

## 4. Building the Project (Maven)

Open a terminal in the root project folder (`SmartCity360_OODP_II_Project`):

```bash
# 1. Clean previous build artifacts and compile
mvn clean compile

# 2. Run all unit tests
mvn test

# 3. Package WAR application
mvn clean package
```

Upon successful build, Maven produces the deployable artifact:
`target/SmartCity360.war`

---

## 5. Deployment Instructions

### Option A: Deployment to Payara Server 6 (Recommended)

1. Start Payara Server 6:
   ```bash
   asadmin start-domain
   ```
2. Deploy the WAR file via Payara CLI:
   ```bash
   asadmin deploy --contextroot /SmartCity360 target/SmartCity360.war
   ```
3. Alternatively, copy `target/SmartCity360.war` directly into the Payara autodeploy directory:
   `<PAYARA_HOME>/glassfish/domains/domain1/autodeploy/`
4. Access the web application at:
   `http://localhost:8080/SmartCity360/`

### Option B: Running in IntelliJ IDEA / NetBeans

1. Open the project folder as an existing Maven project.
2. In IntelliJ IDEA:
   - Go to **Run** &rarr; **Edit Configurations...** &rarr; Add New Configuration (+).
   - Select **Payara Server** &rarr; **Local**.
   - In the **Deployment** tab, add `SmartCity360:war` artifact with Application Context `/SmartCity360`.
   - Click **Run** or **Debug**.
3. In Apache NetBeans:
   - Right-click the project &rarr; **Properties** &rarr; **Run**.
   - Set Server to **Payara Server**.
   - Right-click project &rarr; **Run**.

---

## 6. Application URLs & Navigation Guide

| Module | URL | Feature Description |
| :--- | :--- | :--- |
| **Executive Dashboard** | `http://localhost:8080/SmartCity360/` or `/dashboard` | System overview, live KPIs, grid load stats, pattern cards, and reset control. |
| **Part A: Decorator** | `http://localhost:8080/SmartCity360/security-stream` | Dynamic security stream workbench: toggles authentication, encryption, and compression; reversible decryption. |
| **Part B: Composite** | `http://localhost:8080/SmartCity360/zone-hierarchy` | Hierarchical smart zone tree: triggers uniform shutdown/restore commands and aggregates energy kW at any tier. |
| **Part C: Chain of Resp.** | `http://localhost:8080/SmartCity360/complaints` | Citizen incident portal: dispatches complaints based on severity (Low, Medium, High, Critical) with traceable audit trails. |
| **Part D: Flyweight** | `http://localhost:8080/SmartCity360/streetlights` | Streetlight fleet management: shared luminaire pool, district batch operations, and live memory scalability benchmark. |
| **Part E: Interpreter** | `http://localhost:8080/SmartCity360/policies` | Municipal policy engine: ambient telemetry slider simulator, AST parser, and interactive custom DSL playground. |
| **Data Reset Utility** | `http://localhost:8080/SmartCity360/reset-demo-data` | Resets all in-memory repository states back to initial seed data. |

---

## 7. Demo Workflow for Every Pattern

### Workflow 1: Dynamic Security Stream (Decorator Pattern)
1. Navigate to **Part A: Decorator** (`/security-stream`).
2. Click any sample meter button (e.g. `MTR-DOWNTOWN-101`) to load realistic energy telemetry JSON.
3. Toggle the decorator layers using the switches:
   - Enable **Authentication** (HMAC-SHA256 signature).
   - Enable **Encryption** (AES-128-CBC cipher).
   - Enable **Compression** (GZIP stream deflate).
4. Click **Transmit Through Decorated Pipeline**.
5. Observe the active pipeline steps, compressed ratio, and output ciphertext packet.
6. Copy the secured packet, paste into the **Telemetry Receiver** form, and click **Verify, Decrypt & Decompress**.
7. Confirm that the original JSON telemetry is recovered with cryptographic integrity verified.

### Workflow 2: Hierarchical Smart Zones (Composite Pattern)
1. Navigate to **Part B: Composite** (`/zone-hierarchy`).
2. Inspect the top-level Metropolis KPI summary cards (aggregated kW, energized facilities).
3. Click **Shutdown District** on *Downtown Financial & Civic District*.
4. Notice that power is cut off across all descendant streets (Grand Ave, Market St) and buildings (City Hall, Bank Tower), and total city load drops accordingly.
5. Click **Shutdown Building** on a specific facility (e.g. *Metro City Hall*), observing individual state transition without affecting peer facilities.
6. Click **Add Facility Leaf** in the top bar to dynamically add a new building leaf into any street composite at runtime.

### Workflow 3: Citizen Complaint Escalation (Chain of Responsibility)
1. Navigate to **Part C: Chain of Resp.** (`/complaints`).
2. Click the quick preset button **Low (Staff)** and click **Dispatch Through Escalation Chain**.
   - Notice that Local Field Staff resolves the issue immediately in 1 step.
3. Click the quick preset button **High (City Mgr)** and submit.
   - Notice that Local Field Staff inspects and escalates &rarr; Supervisor inspects and escalates &rarr; City Manager resolves with authorized contractor dispatch.
4. Click the quick preset button **Critical (Emergency)** and submit.
   - Observe full escalation to the Disaster Management & Emergency Response Directorate.
5. In the complaints table, click **Audit Trail** to view the chronological timeline of timestamps, officer names, roles, and action notes.

### Workflow 4: Smart Streetlight Fleet (Flyweight Pattern)
1. Navigate to **Part D: Flyweight** (`/streetlights`).
2. Review the **Shared Intrinsic Flyweight Pool** table: only 4 `StreetlightType` instances exist in heap memory for the entire city!
3. Review the **Scalability & Memory Footprint Benchmark** table:
   - Compare naive heavyweight allocation vs. Flyweight allocation at 1,000, 10,000, and 50,000 units.
   - Note the **42%–53% measured net live heap savings (85.4% theoretical per-instance footprint reduction)** and elimination of string duplication.
4. In the **Batch District Lighting Command** panel, select a district, adjust brightness to 40%, choose *DIMMED*, and click **Apply Batch Command**.
5. Observe all streetlights in that district adjust their active power draw via the shared flyweight method.

### Workflow 5: Municipal Policy DSL (Interpreter Pattern)
1. Navigate to **Part E: Interpreter** (`/policies`).
2. Set the ambient telemetry sliders:
   - Zoning: `RESIDENTIAL`
   - Time of Day: `23h:00` (11 PM)
   - Noise Level: `65 dB`
3. Click **Evaluate All Active Policies Against Telemetry**.
4. Observe that *POL-001 (Residential Nighttime Noise Limit)* is marked **TRIGGERED / VIOLATION**, showing the AST evaluation trace and automated citation consequence.
5. Move the Noise Level slider down to `45 dB` and re-evaluate: notice the rule status flips to **COMPLIANT**.
6. In the **Ad-Hoc Custom DSL Expression Playground**, type:
   `airQualityAqi > 120 OR (zone == 'DOWNTOWN' AND hour BETWEEN 7 AND 9)`
   and click **Parse & Interpret Custom Expression** to see custom AST generation and dynamic evaluation.

---

## 8. Troubleshooting & FAQ

- **Q: Do I need to configure MySQL, PostgreSQL, or an external database?**
  - **A:** No. SmartCity360 uses thread-safe in-memory repositories initialized by `AppContext`. The application starts instantly and runs with zero external configuration.
- **Q: How do I restore clean sample data if I modified states during testing?**
  - **A:** Click the **Reset Data** button in the navigation bar, or navigate to `/reset-demo-data`.
- **Q: Payara fails to start with port conflict on 8080?**
  - **A:** Change the HTTP listener port using `asadmin set configs.config.server-config.network-config.network-listeners.network-listener.http-listener-1.port=8090`.
- **Q: ClassNotFoundException or Jakarta namespace issues?**
  - **A:** This project uses Jakarta EE 10 (`jakarta.servlet.*`). Ensure you are deploying to Payara Server 6+. Do not deploy to older Java EE 8 servers (such as Payara 5 or GlassFish 4/5) which use the legacy `javax.*` namespace.

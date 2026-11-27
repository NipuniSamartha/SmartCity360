# SmartCity360 - 10 to 15 Minute Recorded Demonstration Video & VIVA Presentation Script
### JIAT Object Oriented Design Patterns II Final Assessment (JIAT/OODP II/EX/01)
**UrbanTech Solutions &bull; Java Institute for Advanced Technology**

```
========================================================================================
Presentation Title : SmartCity360 – Design Pattern Architecture & Live Demonstration
Target Duration    : 12 to 14 Minutes (within the 10–15 minute assessment requirement)
Format             : Screen Recording with Webcam Overlay & Audio Narration
Application Target : Payara Server 6 / Jakarta EE 10 / Bootstrap 5
========================================================================================
```

---

## VIDEO TIMELINE OVERVIEW

| Timestamp | Segment Title | Focus & Core Concept |
| :---: | :--- | :--- |
| **00:00 - 01:30** | **Segment 1:** Introduction & System Architecture | Problem introduction, technology stack, layered architecture, and in-memory persistence. |
| **01:30 - 03:45** | **Segment 2:** Part A – Decorator Pattern | Dynamic security wrappers for energy meter data streams (Auth, Encrypt, Compress). |
| **03:45 - 06:00** | **Segment 3:** Part B – Composite Pattern | Hierarchical smart zone tree, uniform `shutdownPower()` and recursive usage reporting. |
| **06:00 - 08:15** | **Segment 4:** Part C – Chain of Responsibility | Citizen incident escalation based on severity with complete audit trail traceability. |
| **08:15 - 10:30** | **Segment 5:** Part D – Flyweight Pattern | Smart streetlight fleet, intrinsic vs extrinsic state, and measured 42%–53% live JVM heap savings benchmark. |
| **10:30 - 12:45** | **Segment 6:** Part E – Interpreter Pattern | Municipal policy mini-language (DSL), recursive descent parser, and live AST evaluation. |
| **12:45 - 14:00** | **Segment 7:** Verification, JUnit Tests & Conclusion | Maven test execution, code quality, and closing VIVA remarks. |

---

## DETAILED CUE-BY-CUE SCRIPT

### SEGMENT 1: INTRODUCTION & SYSTEM ARCHITECTURE (00:00 - 01:30)

#### 🎬 Screen Action:
- Open browser to `http://localhost:8080/SmartCity360/dashboard`.
- Point mouse to the navbar brand badge **"SmartCity360 - JIAT OODP II"**, and scroll across the top KPI cards (Grid Load, Citizen Incidents, Streetlight Fleet, Active DSL Policies).
- Briefly switch to the IDE showing the clean project structure (`model`, `repository`, `service`, `pattern`, `controller`, `webapp`).

#### 🎙️ Presenter Script:
> *"Hello, respected examiners and faculty of the Java Institute for Advanced Technology. My name is [Your Name], Senior Software Architect representing UrbanTech Solutions.*
> 
> *Today, I am proud to present **SmartCity360**, an enterprise municipal management platform developed for the Object Oriented Design Patterns II Final Assessment (JIAT/OODP II/EX/01).*
> 
> *In a modern smart city, municipal authorities face complex challenges: securing edge sensor streams, coordinating hierarchical city zones, escalating citizen complaints across departmental hierarchies, managing tens of thousands of IoT devices without memory exhaustion, and dynamically enforcing municipal bylaws.*
> 
> *To solve these real-world problems, we built SmartCity360 on **Java 17 (LTS)** and **Jakarta EE 10**, targeting **Payara Server 6**. The application uses a clean multi-tier architecture with model, repository, service, and servlet controller layers. Notice that we have engineered a high-performance in-memory repository layer with realistic municipal seed datasets, meaning the entire platform runs portably with zero external database configuration.*
> 
> *Over the next 12 minutes, I will walk you through our working implementation of all five compulsory design patterns: Decorator, Composite, Chain of Responsibility, Flyweight, and Interpreter."*

---

### SEGMENT 2: PART A – DECORATOR PATTERN (01:30 - 03:45)

#### 🎬 Screen Action:
- In browser navbar, click **Part A: Decorator** (`/security-stream`).
- Point out the Architectural Justification callout at the top.
- Click the preset button **`MTR-DOWNTOWN-101`** to populate the raw JSON telemetry.
- Show the three layer toggles: **Authentication (HMAC-SHA256)**, **Encryption (AES-CBC 128-bit)**, and **Compression (GZIP Deflate)**.
- First, leave only **Authentication** enabled & click **"Transmit Through Decorated Pipeline"**.
  - Show the resulting output starting with `SC360-AUTH::`.
- Next, enable **all three checkboxes** and click **"Transmit Through Decorated Pipeline"**.
  - Show the 4-layer active pipeline stack, the byte size reduction, and copy the encrypted ciphertext.
- Paste the ciphertext into the **Telemetry Receiver** form below and click **"Verify, Decrypt & Decompress"**.
  - Show the green success message and the perfectly recovered plaintext JSON.
- Alter one character in the ciphertext to simulate network tampering and click decode again to show the **Security Violation / Integrity Failure** alert.

#### 🎙️ Presenter Script:
> *"Let us begin with **Part A: Dynamic Security Wrappers for Data Streams**, where we applied the **Decorator Pattern**.*
> 
> *Here on the screen, our smart energy meters transmit sensitive electrical telemetry—voltage, current, and kilowatt-hours—across public networks. Different environments require different security wrappers. A naive inheritance approach would cause a class explosion of $2^N$ subclasses.*
> 
> *Instead, our `EnergyMeterDataStream` implements the `DataStream` interface. We created an abstract `DataStreamSecurityDecorator` and three concrete decorators: `AuthenticationDecorator`, `EncryptionDecorator`, and `CompressionDecorator`.*
> 
> *Watch this live demonstration: I will select meter `MTR-DOWNTOWN-101`. With all three security toggles active, I click 'Transmit'. The stream passes through GZIP compression first, then AES-128 CBC encryption with a dynamic initialization vector, and finally HMAC-SHA256 digital signing.*
> 
> *Notice our payload inspector: the original 218-byte JSON has been securely wrapped into this encrypted packet. Now, to prove reversibility, I paste this packet into our inbound receiver and click 'Verify, Decrypt & Decompress'. The pipeline verifies the HMAC cryptographic signature, decrypts the ciphertext, and decompresses the stream back into identical raw JSON.*
> 
> *Furthermore, if an attacker tampers with a single character in transit—as I am doing now—the Authentication decorator instantly catches the signature mismatch and throws a SecurityException, preserving full grid integrity."*

---

### SEGMENT 3: PART B – COMPOSITE PATTERN (03:45 - 06:00)

#### 🎬 Screen Action:
- In navbar, click **Part B: Composite** (`/zone-hierarchy`).
- Show the top-level Metropolis summary KPI cards ($5,280.0\text{ kW}$ total grid load, 13 energized buildings).
- Point mouse to the hierarchical tree structure:
  - Root: **Metro City 360 Metropolis** (City Level)
  - Children: **Downtown Financial**, **Innovation Tech Park**, **Green Valley**, **Harbor Logistics** (District Level)
  - Children: **Grand Avenue**, **Alan Turing Blvd**, **Maple Terrace** (Street Level)
  - Leaves: **City Hall**, **Hospital**, **Schools**, **Substations** (Building Level)
- Click **"Shutdown District"** on *Downtown Financial & Civic District*.
  - Show that power switches to `BLACKOUT` on Downtown, all nested streets and buildings turn off, and the total city load immediately drops by ~1,500 kW!
- Click **"Restore District"** to re-energize Downtown.
- Point to an individual building: click **"Turn Off"** on *Metro City Hall*.
  - Show that City Hall goes to `STANDBY OFF`, while peer buildings remain energized.
- Click **"Add Facility Leaf"** button in top bar:
  - Add `BLD-NEW-99`, "Metropolitan AI Supercomputing Hub", 950 kW to *Grand Avenue*.
  - Submit modal: show the new building appears immediately in the tree and city load increases.

#### 🎙️ Presenter Script:
> *"Next is **Part B: Hierarchical Structure of Smart Zones**, where we implemented the **Composite Pattern**.*
> 
> *Municipal territory is inherently hierarchical: City contains Districts, Districts contain Streets, and Streets contain individual Building facilities. We must be able to execute commands like 'shutdown power' or 'report energy usage' uniformly at any level.*
> 
> *Our component interface is `ZoneComponent`. Individual buildings are represented by the `BuildingZone` leaf, while City, District, and Street are represented by `ZoneComposite`.*
> 
> *Notice the key architectural elegance: the client code invokes `shutdownPower()` or `reportEnergyUsageKw()` with the **exact same method signature**, regardless of whether we are addressing a single building or the entire metropolis.*
> 
> *Watch this: on Downtown District, I click 'Shutdown District'. The command propagates recursively down to Grand Avenue and Market Street, cutting power to all commercial towers. Notice our aggregated city load card immediately updates in real-time by summing only active loads.*
> 
> *Now I restore the district. Furthermore, because leaves and composites are treated uniformly, we can dynamically add new facilities at runtime—as I just did with the new AI Supercomputing Hub—and the entire tree adapts seamlessly without any code changes."*

---

### SEGMENT 4: PART C – CHAIN OF RESPONSIBILITY (06:00 - 08:15)

#### 🎬 Screen Action:
- In navbar, click **Part C: Chain of Resp.** (`/complaints`).
- Show the Complaint Intake form and the quick preset buttons.
- Click **Low (Staff)** preset (Streetlight flicker) & click **"Dispatch Through Escalation Chain"**.
  - Show the complaints table: Complaint `CMP-105` is created and resolved immediately by *Local Field Staff*.
  - Click **"Audit Trail"** to show a 1-step resolution timeline.
- Click **Medium (Supervisor)** preset (Water pipe leak) & submit.
  - Open audit trail: show Step 1 was Local Staff inspecting & escalating; Step 2 was Supervisor resolving.
- Click **High (City Mgr)** preset (Transformer grid failure) & submit.
  - Open audit trail: show 3-step escalation path (Staff &rarr; Supervisor &rarr; City Executive Manager).
- Click **Critical (Emergency)** preset (Gas leak / Chemical hazard) & submit.
  - Open audit trail: show 4-step escalation reaching Director Marcus Chen at Civil Defense & Disaster HQ, triggering emergency crisis protocol.

#### 🎙️ Presenter Script:
> *"Turning to **Part C: Escalation of Citizen Complaints**, we implemented the **Chain of Responsibility Pattern**.*
> 
> *When residents report incidents, the severity dictates who has the authority to respond. Frontline staff can resolve minor issues, but high-voltage transformer explosions or hazardous spills require supervisory, mayoral, or emergency directorate intervention.*
> 
> *Rather than hardcoding conditional if-else statements in our controllers, we created an abstract `ComplaintHandler` and concrete handlers: `LocalStaffHandler`, `SupervisorHandler`, `CityManagerHandler`, and `EmergencyDirectorHandler`.*
> 
> *The complaint portal simply dispatches the request to the head of the chain. Watch our live demonstration:*
> 
> *First, I submit a LOW severity issue—a flickering pedestrian lamp. The Local Staff inspects and resolves it immediately in one step.*
> 
> *Next, I lodge a HIGH severity transformer blowout. Notice our audit trail: Local Staff inspects the incident, determines it exceeds their delegation threshold, and forwards it. The Supervisor reviews it and escalates it to Commissioner Elena Rostova, the City Manager, who authorizes emergency contractor funding.*
> 
> *Finally, for a CRITICAL chemical hazard, the chain routes all the way to the Emergency Response Directorate to initiate civil defense triage.*
> 
> *Every step is permanently recorded in an immutable `EscalationLogEntry` trail, achieving both **complete decoupling** between citizen and resolver, and **100% audit compliance and traceability**."*

---

### SEGMENT 5: PART D – FLYWEIGHT PATTERN (08:15 - 10:30)

#### 🎬 Screen Action:
- In navbar, click **Part D: Flyweight** (`/streetlights`).
- Point to the **Shared Intrinsic Flyweight Pool** table:
  - Show the 4 shared models: *Philips RoadStar (90W)*, *Cree Expressway (150W)*, *Osram EcoSolar (60W)*, *GE Heritage (75W)*.
- Point to the **Memory Footprint Benchmark Table**:
  - Walk through the numbers for 1,000, 10,000, and 50,000 units.
  - Highlight: At 50,000 units, naive allocation requires $18.31\text{ MB}$ of instance data, while Flyweight requires only $2.67\text{ MB}$ (an 85.4% theoretical reduction); in live JVM heap allocation tests, Flyweight saves over **$8.9\text{ MB}$ of live heap** (a measured **42.3% net runtime reduction**)!
- In the **Batch District Lighting Command** panel:
  - Select *Downtown Financial*, set brightness slider to `40%`, status to `DIMMED`, and click **Apply Batch Command**.
  - Show the deployed streetlights table updating: every light in Downtown dims to 40% and power draw drops accordingly.

#### 🎙️ Presenter Script:
> *"Now let us examine **Part D: Efficient Management of Smart Streetlights**, powered by the **Flyweight Pattern**.*
> 
> *In a metropolis with 50,000 smart streetlights, a naive object-oriented model duplicates bulky strings and hardware specs—such as luminaire model names, optics, manufacturer details, and firmware versions—inside every single object. This quickly bloats heap memory and triggers severe garbage collector pauses.*
> 
> *The Flyweight pattern elegantly solves this by partitioning state:*
> - *Our **Intrinsic State** is invariant: model code, wattage, optics, lumens, and firmware. This is instantiated once and pooled inside `StreetlightTypeFactory`.*
> - *Our **Extrinsic State** is unique: GPS coordinates, street address, live dimming level, and burning hours, held in lightweight `StreetlightContext` objects.*
> 
> *Look at our live benchmark table on screen: for 50,000 deployed streetlights, naive allocation consumes over $18.3\text{ MB}$ of heap just for streetlight objects and string references. With Flyweight, the entire 50,000-unit fleet requires only $2.67\text{ MB}$—achieving an 85.4% theoretical instance-level footprint reduction. Furthermore, our live JVM runtime benchmark measures a **42.3% net live heap savings**, preserving over $8.9\text{ MB}$ of RAM and eliminating 250,000 redundant String allocations!*
> 
> *Notice also the operational responsiveness: when I issue a batch command to dim Downtown to 40%, the operation passes the extrinsic context into the shared flyweight method, adjusting grid power draw across dozens of streetlights instantly without any memory allocation overhead."*

---

### SEGMENT 6: PART E – INTERPRETER PATTERN (10:30 - 12:45)

#### 🎬 Screen Action:
- In navbar, click **Part E: Interpreter** (`/policies`).
- Show the **Ambient City Telemetry Simulator (PolicyContext)** panel with sliders for:
  - Zoning: `RESIDENTIAL`
  - Hour of day: `23h` (11 PM)
  - Noise level: `65 dB`
  - Air Quality AQI: `95`
- Click **"Evaluate All Active Policies Against Telemetry"**.
  - Show that Rule `POL-001` (Residential Nighttime Noise Limit) is flagged **TRIGGERED / VIOLATION**, displaying the AST trace and automated $250 citation.
- Now, move the Noise slider down to `48 dB` and re-evaluate.
  - Show that `POL-001` flips to **COMPLIANT**!
- Scroll down to the **Ad-Hoc Custom DSL Expression Playground**:
  - Type: `airQualityAqi > 120 OR (zone == 'DOWNTOWN' AND hour BETWEEN 7 AND 9)`
  - Click **"Parse & Interpret Custom Expression"**.
  - Show the parsed AST string representation: `((airQualityAqi > '120') OR ((zone == 'DOWNTOWN') AND (hour BETWEEN 7 AND 9)))` and the evaluation outcome.

#### 🎙️ Presenter Script:
> *"Our final design pattern is **Part E: Interpreting City Policies Defined in DSL**, using the **Interpreter Pattern**.*
> 
> *City operational bylaws—such as noise curfews, freight loading windows, and low-emission congestion zones—change frequently through municipal council resolutions. Hardcoding these rules in Java classes would require constant code changes and redeployments.*
> 
> *We designed a municipal Domain-Specific Language (DSL) along with a recursive descent parser in `PolicyDslParser`. The parser compiles rule strings into an executable **Abstract Syntax Tree (AST)** composed of:*
> - *Terminal Expressions: `ComparisonExpression`, `TimeRangeExpression`, and `BooleanLiteralExpression`.*
> - *Non-Terminal Expressions: `AndExpression`, `OrExpression`, and `NotExpression`.*
> 
> *The AST evaluates against our ambient `PolicyContext` symbol table. Watch this in action:*
> 
> *Currently, our simulator is set to a RESIDENTIAL zone at 23:00 hours with a noise reading of 65 decibels. When I click 'Evaluate', the engine parses the rule: `zone == 'RESIDENTIAL' AND hour BETWEEN 22 AND 6 AND noiseLevel > 55.0`.*
> 
> *The rule triggers a VIOLATION, enacts an automated civil citation, and outputs the exact AST trace. When I slide the noise level down to 48 decibels, the interpreter instantly evaluates the rule as COMPLIANT.*
> 
> *Even more powerful is our Custom DSL Playground: administrators can enter ad-hoc expressions with logical AND, OR, NOT, and parentheses, and our parser dynamically compiles and evaluates the new syntax on the fly with zero server restarts."*

---

### SEGMENT 7: VERIFICATION, JUNIT TESTS & CONCLUSION (12:45 - 14:00)

#### 🎬 Screen Action:
- Switch to the IDE / Terminal showing the project folder.
- Highlight the `src/test/java/com/smartcity/test/` directory.
- Run the JUnit 5 test suite: show all test classes (`DecoratorPatternTest`, `CompositePatternTest`, `ChainOfResponsibilityTest`, `FlyweightPatternTest`, `InterpreterPatternTest`) passing with **100% green checkmarks**.
- Switch back to the browser on the Dashboard page.

#### 🎙️ Presenter Script:
> *"To ensure academic and industry-grade software reliability, we implemented a comprehensive unit test suite using JUnit 5.*
> 
> *As you can see in our test runner, every single pattern is verified:*
> - *Decorator tests verify cryptographic tamper detection and reversibility.*
> - *Composite tests verify recursive power shutdown and aggregated calculations.*
> - *Chain of Responsibility tests verify multi-tiered SLA escalations.*
> - *Flyweight tests verify object reference equality with `assertSame()` and memory savings.*
> - *Interpreter tests verify AST precedence, boolean logic, and error handling.*
> 
> *In conclusion, **SmartCity360** proves how the disciplined application of Object-Oriented Design Patterns transforms a complex municipal platform into a modular, scalable, extensible, and high-performance system.*
> 
> *Thank you very much for your time and evaluation. I welcome your questions during the VIVA session."*

---

## PRESENTATION & RECORDING CHECKLIST
- [x] Microphone and screen recording software (OBS Studio / Loom / Camtasia) configured for 1080p 60fps.
- [x] Payara Server 6 running locally on port 8080 with application deployed at `/SmartCity360`.
- [x] Browser tabs opened to Dashboard, Decorator, Composite, Chain of Responsibility, Flyweight, and Interpreter views.
- [x] IDE opened with project hierarchy and JUnit 5 test classes ready for verification.
- [x] Rehearsed timing verified between 12 and 14 minutes.
- [x] Video exported in MP4 format as required by Part F-5c of the assessment specification.

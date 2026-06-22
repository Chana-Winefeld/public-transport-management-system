# 🚌 Real-Time Public Transport Management System
> **A High-Performance Java Backend Engine Powered by Spring Boot & Maven**

---

## 💻 Core Engine Capabilities

### 🔹 Administrative Gateway (Manager Modules)
* **Dynamic Dispatch Optimization:** Automated generation of new transit runs syncing route, driver, and vehicle metadata.
* **Route Lifecycle Control:** Dynamic node insertion and removal within a specific route, complete with automatic sequence re-indexing.

### 🔹 High-Availability Passenger Services ("Kal-Kav")
* **Predictive Dynamic Intake:** Advanced querying to compute live bus arrival predictions using specific station and line inputs.
* **Transit Geometry Tracking:** Live simulation mapping vehicle coordinates relative to active routes.
* **Temporal Scheduling Matrices:** Highly optimized retrieval pipelines for dispatch logs, localized time ranges, and end-of-day final runs.

---

## 🛠️ Tech Stack & Constraints
* **Platform & Runtime:** `Java` Ecosystem
* **Build Infrastructure:** `Maven` Framework / Wrapper Configuration
* **Architecture Style:** Decoupled REST API Architecture
* **Deterministic Assumptions:** System baseline operates on a fixed 1-minute transit interval between consecutive stops with standardized daily recurrence patterns.

---

## 📂 Repository Blueprint

```text
demo/
│
├── src/                    # Source Code (Core Logic & Route Handlers)
├── data/                   # Encapsulated application data persistence layers
├── .mvn/                   # System-level Maven wrapper configurations
├── pom.xml                 # Strict dependency build matrices
└── .gitignore              # Production-grade global repository exclude rules
⚙️ Local Development Setup
📥 1. Environment Build Execution
# Clean cached artifacts and compile the production pipeline (Windows)
mvnw.cmd clean install

# Clean cached artifacts and compile the production pipeline (macOS / Linux)
./mvnw clean install
📤 2. Application Boot
# Launch the Spring Boot application server
./mvnw spring-boot:run

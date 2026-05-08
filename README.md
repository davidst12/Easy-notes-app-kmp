# Easy Notes

A cross-platform mobile application for note management, built with **Kotlin Multiplatform (KMP)**. This project demonstrates a shared-logic architecture that delivers a native experience on both **Android** and **iOS** from a single codebase.

## 🚀 Project Overview
The goal of this project was to explore the capabilities of **KMP** to share business logic, data persistence, and dependency injection while maintaining high performance and native UI standards.

* **Dual Platform:** Fully functional on Android and iOS.
* **Local Persistence:** Robust offline-first approach using Room.
* **Architecture:** Clean, scalable MVVM structure.

## 🛠 Tech Stack & Tools

| Category | Technology |
| :--- | :--- |
| **Language** | Kotlin |
| **Framework** | Kotlin Multiplatform (KMP) |
| **Database** | Room (KMP version) |
| **Preferences** | DataStore / Preferences Database |
| **DI** | Koin |
| **Testing** | Kotlin Test / Kover |
| **Architecture** | MVVM (Model-View-ViewModel) |

## 🏗 Architecture & Modularity
The project is built on a modular **MVVM** architecture, divided into four core modules to ensure high maintainability, testability, and a clear separation of concerns:

*   **Data Module:** Handles all data persistence and external communication. It implements the **Room Database** for structured storage and the **Preferences Database** for settings.
*   **Domain Module:** It contains the business logic, models, and Use Cases (Interactors).
*   **DI (Dependency Injection) Module:** It manages the lifecycle of components and provides the necessary dependencies (like database or ViewModels) to both Android and iOS platforms.
*   **Presentation Module:** Responsible for the UI state management.

## 💾 Data Management
* **Room Database:** Used for structured data storage of notes. This project implements the KMP-compatible version of Room to share entities and DAOs across platforms.
* **Preferences Database:** Implemented for lightweight key-value storage (e.g., user settings, theme toggles).

## 🧪 Testing & Quality Assurance
The project emphasizes reliability through different testing tiers:
* **Unit Tests:** Validating business logic and Use Cases in the shared module.
* **End-to-End (E2E) Tests:** Automated flows executed on emulators to ensure the integration of all layers works as expected.
* **Code Coverage:** Integrated **Kover** to generate detailed reports on the percentage of code verified by unit tests.

> *Note: While the current test suite does not aim for 100% code coverage, it serves as a **functional blueprint for the project's testing infrastructure**. Prioritizing the demonstration of architectural setup over repetitive test writing.*

## 🎨 UI & Design System
The visual identity and user interface were meticulously planned before any code was written:

*   **UI Design (Figma):** Used **Figma** to design the high-fidelity mockups and define the design system (typography, color palette, and component spacing). This ensured visual consistency between platforms.


## 📽 Demo
*TODO (GIF showing the app running on iOS and Android)*
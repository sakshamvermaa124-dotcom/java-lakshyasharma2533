# Week 1 - Core Java OOP & Environment Setup

## 1. Objective

Understand the fundamentals of Core Java OOP and establish the local environment setup for Week 1 milestones.

## 2. Environment & Tooling Setup

- **JDK:** Java 17 / 21 LTS
- **Build Tool:** Apache Maven 3.x
- **IDE:** Visual Studio Code with Java Extension Pack
- **Testing & Logging:** JUnit 5, SLF4J/Logback, GitHub Actions CI

## 3. Core Java OOP Research Summary

- **Encapsulation:** Protecting internal object state by declaring fields `private` and exposing access through controlled methods or immutable `record` constructs.
- **Inheritance:** Enabling code reuse and hierarchy modeling across domain components.
- **Polymorphism:** Decoupling abstractions from concrete implementations via interfaces (e.g., `UserService` interface implemented by `UserServiceImpl`).
- **Abstraction:** Exposing clear interface contracts while encapsulating business rules, validation, and data persistence logic.

## 4. Implementation Status

- Configured local environment, Maven dependencies, and automated test runners.
- Completed Core Java OOP research and setup milestones.


## 5. Testing & Code Review Verification
- **Automated Unit Tests:** Executed test suite via Maven (`mvn clean test`). All unit tests covering model validation, repository persistence, and service business logic passed successfully.
- **Code Review Checklist:**
  - Adherence to clean code and SOLID OOP principles.
  - Proper separation of concerns (DTO, Model, Repository, Service, Exception).
  - Explicit custom exception handling with descriptive SLF4J/Logback logs.
  - No hardcoded secrets or environment-specific values.
- **Build Status:** Green (`BUILD SUCCESS`), CI pipeline verified.
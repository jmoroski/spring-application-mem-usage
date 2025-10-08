# Repository Overview
This repository is a supplement to the blog post at <TBD>.

## Projects
This repository contains three main projects:
- **baseline-commons**
  - A shared Java library providing common utilities and abstractions used across all applications in this repository.
- **baseline**
  - A Spring Boot application that leverages `baseline-commons` for core functionality. It is designed as a standard service with all recommended Spring Boot starters.
- **baseline-no-starters**
  - A minimal Spring Boot application using `baseline-commons`, but without the default Spring Boot starters. This is intended for lightweight deployments or custom starter configurations.

## Artifacts
- **Common Library:**  
  - `baseline-commons` (JAR)

- **Spring Boot Applications:**  
  - `baseline` (JAR)  
  - `baseline-no-starters` (JAR)

- **Docker Images:**  
  - `baseline` (Spring Boot app image)  
  - `baseline-layered` (Spring Boot app image)
  - `baseline-no-starters` (minimal Spring Boot app image)
  - `baseline-no-starters-layered` (minimal Spring Boot app image)

## Getting Started
### Prerequisites

- Java 17+
- Maven
- Docker
- Make

### Build and Run
1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd <repository-directory>
   ```
2. **Build the projects:**
   ```bash
   make build
   ```
3. **Run the services:**
   ```bash
   make run
   ```
4. **Stop the services:**
   ```bash
    make stop
    ```
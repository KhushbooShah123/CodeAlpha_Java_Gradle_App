# CodeAlpha Task 3: Java Application using Gradle

## 📋 Overview
This project demonstrates Java build automation using **Gradle** and integration of a **CI/CD pipeline using GitHub Actions**.

The application is built with Java 17 and uses Gradle for dependency management, build automation, and continuous integration workflows.

## 🛠️ Tech Stack
- **Language:** Java 17
- **Build Tool:** Gradle
- **Dependency Management:** Gson (Google JSON Library)
- **CI/CD:** GitHub Actions

## 🚀 CI/CD Pipeline Workflow
This repository uses **GitHub Actions** to automate the build process.

On every push to the `main` branch, the pipeline performs the following steps:

1. Checks out the repository code.
2. Sets up **JDK 17** environment.
3. Configures **Gradle**.
4. Builds the Java application using `gradle build`.
5. Resolves and downloads dependencies automatically.
6. Generates build artifacts (`.jar` file).
7. Uploads the generated artifact.

You can monitor live pipeline executions in the **Actions** tab of this repository.

## ▶️ Run Locally

Clone the repository:

```bash
git clone https://github.com/KhushbooShah123/CodeAlpha_Java_Gradle_App.git
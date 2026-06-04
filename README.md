# CodeAlpha Task 3: Java Application using Gradle

## 📋 Overview

This project demonstrates Java build automation using **Gradle** and the integration of a **CI/CD pipeline using GitHub Actions**.

The application is built with **Java 17** and uses Gradle for dependency management, build automation, and continuous integration workflows.

---

## 🛠️ Tech Stack

* **Language:** Java 17
* **Build Tool:** Gradle
* **Dependency Management:** Gson (Google JSON Library)
* **CI/CD Platform:** GitHub Actions
* **Repository Hosting:** GitHub

---

## 📂 Project Structure

```text
.
├── .github/
│   └── workflows/
│       └── ci.yml
├── codealpha/
│           └── App.java
├── build.gradle
├── settings.gradle
├── screenshots/
│   ├── pipeline-history.png
│   └── build-success.png
└── README.md
```

---

## 🚀 CI/CD Pipeline Workflow

This repository uses **GitHub Actions** to automate the build process.

On every push to the `main` branch, the pipeline automatically performs the following steps:

### 1. Checkout Code

Downloads the latest source code from the repository.

### 2. Set Up JDK 17

Configures Java 17 on the GitHub Actions runner.

### 3. Setup Gradle

Initializes Gradle and prepares the build environment.

### 4. Build with Gradle

Compiles the Java application and resolves dependencies from Maven Central.

### 5. Upload Artifact

Stores the generated build artifact for future use or deployment.

---

## 📸 Output Verification (CI/CD Proof)

### 1. Iterative Pipeline Execution

This screenshot demonstrates a real-world DevOps troubleshooting scenario. The initial workflow execution failed because the `ci.yml` file was not placed inside the correct `.github/workflows/` directory.

After correcting the repository structure, subsequent pushes triggered the workflow successfully.

![Pipeline History](screenshots/pipeline-history.jpeg)

### 2. Successful Build Logs

This screenshot shows the successful GitHub Actions run where Gradle 9.5.1 compiled the application, resolved dependencies, and completed the build successfully.

![Build Success](screenshots/build-success.png)

### Result

* GitHub Actions Workflow Executed Successfully
* Gradle Build Completed Without Errors
* Dependencies Resolved Automatically
* CI/CD Pipeline Passed
* Build Artifact Generated Successfully

---

## ▶️ How to Run Locally

### Clone the Repository

```bash
git clone https://github.com/KhushbooShah123/CodeAlpha_Java_Gradle_App.git
cd CodeAlpha_Java_Gradle_App
```

### Build the Application

```bash
gradle build
```

### Run the Application

```bash
gradle run
```

---

## 🎯 Skills Learned

* Java Application Development
* Build Automation using Gradle
* Dependency Management using Maven Central
* CI/CD Pipeline Creation with GitHub Actions
* YAML Workflow Configuration
* Cloud-Based Build Execution
* GitHub Actions Artifact Management
* Real-World CI/CD Troubleshooting
* Repository Structure Best Practices

---

## 🎯 Project Outcome

Successfully automated the build process of a Java application using Gradle and integrated it with a GitHub Actions CI/CD pipeline.

The project demonstrates modern DevOps practices including automated builds, dependency management, workflow automation, artifact generation, and troubleshooting of CI/CD issues.

---

## 👤 Intern

**Khushboo Shah**
**CodeAlpha DevOps Intern**

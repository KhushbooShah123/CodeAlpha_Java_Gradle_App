CodeAlpha Task 3: Java Application using Gradle
📋 Overview
This project demonstrates automating Java project builds using Gradle and integrating it with a CI/CD pipeline via GitHub Actions.

🛠️ Tech Stack
Language: Java 17
Build Tool: Gradle
Dependency Management: Gson (Google JSON library)
CI/CD: GitHub Actions
🚀 CI/CD Pipeline
This repository is configured with GitHub Actions. On every push to the main branch, the following automated steps run:

Checks out the code.
Sets up JDK 17.
Configures Gradle.
Compiles the code and downloads dependencies (gradle build).
Uploads the generated .jar artifact.
(See the 'Actions' tab of this repository to view live pipeline runs!)

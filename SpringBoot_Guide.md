# Creating First Spring Boot Project

## The easiest way to start is via [Spring Initializr](https://start.spring.io/):

1. **Project:** Maven or Gradle.
2. **Language:** Java.
3. **Spring Boot Version:** Use the latest stable version.
4. **Project Metadata:** Group, Artifact, Name, Description, Package name.
5. **Java Version:** 25 (Recommended).
6. **Dependencies:** Add `Spring Web`, `Spring Data JPA`, `MySQL Database`, `H2 Database`, etc.
7. Click **Generate** to download the ZIP, then extract and open it in your IDE (IntelliJ, Eclipse, VS Code).

**Alternative: Creating a Project using IntelliJ IDEA Ultimate**

IntelliJ IDEA Ultimate has a built-in Spring Initializr integration:

1. Open IntelliJ IDEA Ultimate.
2. Click **File** > **New** > **Project**.
3. Select **Spring Initializr** from the left sidebar.
4. Configure the following:
- **Project SDK:** Choose Java 25 (or your preferred version).
- **Spring Initializr Service URL:** Leave as default (`https://start.spring.io`).
5. Click **Next** and fill in:
- **Project Metadata:** Group, Artifact, Name, Description, Package name.
- **Type:** Maven or Gradle.
- **Language:** Java.
- **Packaging:** Jar.
- **Java Version:** 25 (Recommended).
6. Click **Next** and select **Dependencies**:
- Add `Spring Web`, `Spring Data JPA`, `MySQL Driver`, `H2 Database`, etc.
7. Click **Create** to generate the project directly in IntelliJ IDEA.
# Automation Framework 🔧

A **test automation framework** built with **Java 21**, designed for UI and Api testing.  

It leverages the following tools and libraries:

- **Playwright** – fast and reliable UI automation
- **Cucumber (BDD)** – scenario-driven testing with Gherkin
- **JUnit 5** – test execution engine
- **Log4j2** – advanced logging
- **Lombok** – boilerplate reduction
- **Maven** – build tool and dependency management

---

## ⚙️ Requirements

- **Java 21**
- **Maven 3.6+**
- Recommended IDE: IntelliJ IDEA / Eclipse

---

## ▶️ Running the Tests

1. Clone the project:
   - git clone https://github.com/mihai918/automation-framework.git
   - cd automation-framework
2. Install Playwright browsers:
   - mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
3. Run all tests:
   - mvn clean test
4. Run a specific runner:
   - mvn -Dtest=RunnerClass test

 ---
## 📊 Logs, Reports & Screenshots

**Logs**:
- target/test-results/logs/scenario/ → individual log file per scenario
- target/test-results/logs/all_logs.log → consolidated log file for the whole run

**Cucumber Reports**:
- Automatically generated in target/test-results/
- Standard formats (JSON/HTML) compatible with external tools

**Screenshots**:
- Captured after each scenario
- Saved in target/screenshots/

# Playwright Java – Automation Testing Training

A practical learning repository for **Automation Testing with Playwright using Java**.

This repository contains course materials, practical Java examples, automation projects, exercises, presentations, and student reference manuals designed to help learners understand and apply modern browser automation techniques.

The material is organised progressively, from setting up a Playwright Java environment to building and executing maintainable automation testing solutions.

**Training Programme:** NTI Hire Ready  
**Course:** Automation Testing with Playwright  
**Programming Language:** Java

---

## Course Objectives

By completing this training, students should be able to:

- Understand Playwright architecture and its main components.
- Configure and use Playwright with Java and Maven.
- Automate browser interactions and web application workflows.
- Identify web elements using CSS selectors and XPath.
- Implement reliable automated tests using Playwright.
- Understand synchronisation, assertions, and browser management.
- Apply the Page Object Model (POM) design pattern.
- Organise automation code into maintainable projects.
- Debug automation failures and investigate test execution issues.
- Understand reporting and CI/CD integration concepts.

---

## Course Structure

The training is divided into three learning days.

### Day 1 – Playwright Fundamentals

Topics include:

- Introduction to Playwright.
- Playwright architecture.
- Maven project creation and configuration.
- Browser, BrowserContext, and Page.
- Browser navigation and interactions.
- Element identification.
- CSS selectors and XPath.
- Handling web elements.
- Assertions and basic test execution.

### Day 2 – Advanced Automation and Page Object Model

Topics include:

- Advanced browser interactions.
- Handling dynamic web elements.
- Synchronisation and waiting strategies.
- Dropdowns and other interactive elements.
- Alerts and multiple browser pages.
- Page Object Model (POM).
- Reusable automation components.
- Writing maintainable automation code.

### Day 3 – Framework Development and Execution

Topics include:

- Automation framework organisation.
- Test execution and lifecycle management.
- Debugging and troubleshooting.
- Screenshots and trace-based investigation.
- Test reporting.
- Parallel execution concepts.
- Continuous Integration and Continuous Delivery (CI/CD).
- GitHub Actions and automation workflow integration.

---

## Repository Contents

The repository is intended to contain the following resources:

| Directory | Description |
|---|---|
| `lessons/` | Lesson materials and presentations. |
| `presentations/` | Lecture PowerPoint files. |
| `student-manuals/` | Step-by-step setup guides and reference documentation. |
| `examples/` | Practical Playwright Java code examples. |
| `exercises/` | Student exercises and coding challenges. |
| `assignments/` | Practical assignments and homework. |
| `automation-project/` | The main Maven automation project developed throughout the training. |

The directory structure may evolve as additional learning materials are introduced.

---

## Technologies and Tools

The training uses the following technologies:

| Technology | Purpose |
|---|---|
| Java | Programming language. |
| Playwright Java | Browser automation framework. |
| Apache Maven | Dependency and project management. |
| JUnit 5 | Automated test execution and assertions. |
| Visual Studio Code | Development environment. |
| Git and GitHub | Source code management and collaboration. |
| GitHub Actions | CI/CD workflow automation. |

### Main Project Versions

- Java: JDK 17 or later.
- Playwright Java: 1.65.2.
- JUnit: 5.11.0.
- Maven: A compatible Apache Maven installation.

---

## Getting Started

### 1. Install the Prerequisites

Before working with the examples, install:

- Java Development Kit (JDK).
- Apache Maven.
- Visual Studio Code.
- Extension Pack for Java in VS Code.
- Git (recommended).

Verify your Java and Maven installations:

```bash
java -version
mvn -version
```

### 2. Clone the Repository

Open your terminal and execute:

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/playwright-java-automation-training.git
```

Navigate to the repository:

```bash
cd playwright-java-automation-training
```

Open it in Visual Studio Code:

```bash
code .
```

Replace `YOUR_GITHUB_USERNAME` with the GitHub account that hosts this repository.

### 3. Follow the Lessons

Start with Day 1 and follow the lessons in their intended sequence.

Each lesson may include:

- Explanations of important concepts.
- Java code examples.
- Practical demonstrations.
- Exercises and assessments.
- Additional reference material.

Follow the corresponding student manuals for environment setup and practical instructions.

---

## Practice Application

Throughout the practical sessions, we use **SauceDemo** as our primary demonstration application.

Website:

https://www.saucedemo.com/

Test credentials:

| Field | Value |
|---|---|
| Username | `standard_user` |
| Password | `secret_sauce` |

Students can use this application to practise browser navigation, login workflows, element identification, interactions, assertions, and other automation scenarios.

---

## Running the Maven Project

From the directory containing `pom.xml`, execute the following commands.

### Compile the project

```bash
mvn clean compile
```

### Execute automated tests

```bash
mvn clean test
```

Refer to the individual lesson manuals for additional setup instructions and application-specific execution commands.

---

## Learning Guidelines

To get the most out of this training:

1. Follow the lessons in sequence.
2. Understand the purpose of each Playwright component before using it.
3. Practise writing Java code rather than simply copying examples.
4. Complete the exercises associated with each lesson.
5. Investigate errors and understand their root causes.
6. Compare Playwright approaches with Selenium concepts you already know.
7. Keep your local project updated with the latest learning examples.

**The objective is not simply to learn Playwright methods. It is to develop the ability to design, implement, execute, and troubleshoot reliable browser automation solutions.**

---

## Official Documentation

Use the following official resources as technical references:

- [Playwright Java Documentation](https://playwright.dev/java/docs/intro)
- [Playwright Java Writing Tests](https://playwright.dev/java/docs/writing-tests)
- [Apache Maven Documentation](https://maven.apache.org/guides/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Visual Studio Code Java Documentation](https://code.visualstudio.com/docs/java/java-tutorial)
- [GitHub Documentation](https://docs.github.com/)

---

## Contribution and Updates

This repository is maintained as a learning resource for the training programme.

Course examples, exercises, and documentation may be updated as the training progresses.

Students are encouraged to practise, explore the examples, and use the repository as a reference when developing their own automation testing projects.

---

**Happy Learning and Happy Testing!**

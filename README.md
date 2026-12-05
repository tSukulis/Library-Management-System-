# Library Management System

[![Build-Deploy](https://github.com/tSukulis/Library-Management-System-/actions/workflows/test.yaml/badge.svg?branch=main&event=push)](https://github.com/tSukulis/Library-Management-System-/actions/workflows/test.yaml)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=bugs)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)

![Java 21](https://img.shields.io/badge/Java-21-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![JUnit 5](https://img.shields.io/badge/Tests-JUnit%205-green)

A Java 21 console application for managing a library’s books, members, and loans. It uses Jackson to read and write records in JSON.

## CI/CD with GitHub Actions

The [Build-Deploy workflow](.github/workflows/test.yaml) validates changes on Linux, Windows, and macOS and publishes a Maven snapshot to Azure Artifacts after a successful push to `main`.

| Stage | What runs |
| --- | --- |
| Lint | Checkstyle runs on Ubuntu before the test matrix starts. |
| Test and analyze | JUnit 5 runs on all three platforms, and each runner publishes its results as a GitHub check. Ubuntu enforces a JaCoCo minimum of 50% line coverage per package and waits for the SonarQube quality gate. |
| Package | After the test matrix passes on a push to `main`, Maven builds the JAR and uploads it as the `Library_jar` workflow artifact. |
| Publish | The deploy job downloads that artifact and publishes the snapshot JAR to an Azure Artifacts Maven feed using credentials stored in GitHub Actions secrets. |

Pull requests targeting `main` run lint and tests. The workflow skips automatic runs for Markdown-only changes and supports manual runs of the validation jobs. Each job caches Maven dependencies, and the Linux test runner also caches Sonar analysis files.

### Local Git hooks

Enable the repository’s [Git hooks](.githooks) from the root of your clone.

```bash
git config --local core.hooksPath .githooks
```

- [Pre-commit](.githooks/pre-commit) was installed with the SonarQube CLI command `sonar integrate git`. It checks for secrets and dependency risks. Git continues with the commit if the CLI is unavailable.
- [Pre-push](.githooks/pre-push) runs `mvn -B test` and blocks the push if the command fails.

## Features

- Add and delete books and members, and track available book copies.
- Search or sort books by title and members by name.
- Borrow and return books using book and member IDs.
- View all loans, active loans, or overdue loans. Look up a member’s full, active, or returned loan history.
- View library statistics from the menu.

## Getting started

Install JDK 21, Maven, and Git, then run these commands from a terminal.

```bash
git clone https://github.com/tSukulis/Library-Management-System-.git
cd Library-Management-System-
mvn clean compile exec:java
```

Enter a menu number and follow the prompts. For example, choose **1** to find a book ID and **2** to find a member ID. Then choose **4** to borrow the book or **5** to return it.

The application loads `books.json`, `members.json`, and `loans.json` from [src/main/resources](src/main/resources) at startup. Choose **20 (Exit)** to save your changes back to those files.

## Tests and code quality

From the repository root, run the JUnit 5 tests and Checkstyle.

```bash
mvn test
mvn checkstyle:check
```

The test phase generates a JaCoCo report at `target/site/jacoco/index.html` and requires at least 50% line coverage per package.

## Project structure

| Path | Contents |
| --- | --- |
| [src/main/java](src/main/java) | `Main` and `Menu`, library models and managers, and JSON loading and storage |
| [src/main/resources](src/main/resources) | JSON data for books, members, and loans |
| [src/test/java](src/test/java) | JUnit tests for the managers and JSON persistence |
| [pom.xml](pom.xml) | Maven dependencies and build configuration |

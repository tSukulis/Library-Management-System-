[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=shazforiot_k8s-beginner-project&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=shazforiot_k8s-beginner-project)
[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=shazforiot_k8s-beginner-project&metric=bugs)](...)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=shazforiot_k8s-beginner-project&metric=vulnerabilities)](...)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=shazforiot_k8s-beginner-project&metric=code_smells)](...)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=shazforiot_k8s-beginner-project&metric=duplicated_lines_density)](...)

# Library Management System

[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=bugs)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=tSukulis_Library-Management-System&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=tSukulis_Library-Management-System)

![Java 21](https://img.shields.io/badge/Java-21-blue)
![Maven](https://img.shields.io/badge/Build-Maven-red)
![JUnit 5](https://img.shields.io/badge/Tests-JUnit%205-green)

A Java 21 console application for managing a library’s books, members, and loans. It uses Jackson to read and write records in JSON.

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

The test phase generates a JaCoCo report at `target/site/jacoco/index.html` and requires at least 50% line coverage per package. The [GitHub Actions workflow](.github/workflows/test.yaml) runs tests on Linux, Windows, and macOS and runs SonarQube analysis on Linux.

## Project structure

| Path | Contents |
| --- | --- |
| [src/main/java](src/main/java) | `Main` and `Menu`, library models and managers, and JSON loading and storage |
| [src/main/resources](src/main/resources) | JSON data for books, members, and loans |
| [src/test/java](src/test/java) | JUnit tests for the managers and JSON persistence |
| [pom.xml](pom.xml) | Maven dependencies and build configuration |

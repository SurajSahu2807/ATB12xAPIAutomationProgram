# ATB12x API Automation Framework

## Overview

This project is part of the **ATB12x API Automation Program**, where API automation testing is implemented using **REST Assured** and **Java** with **Maven** as the build automation tool.

The framework is designed to automate RESTful APIs by validating requests, responses, status codes, headers, payloads, and response schemas. It covers all major HTTP methods and follows industry-standard automation practices.

---

## Tech Stack

* Java
* REST Assured
* Maven
* TestNG
* JSON
* Jackson / Gson
* Allure Reports
* Git & GitHub

---

## Project Objectives

* Learn REST API automation using REST Assured.
* Understand API testing concepts and REST principles.
* Automate CRUD operations using different HTTP methods.
* Validate API responses and response schemas.
* Implement Data-Driven Testing (DDT).
* Generate execution reports.
* Follow industry-standard automation framework practices.

---

## RESTful API Concepts

A RESTful API is an API that follows all six REST architectural constraints:

1. Client-Server Architecture
2. Stateless Communication
3. Cacheability
4. Uniform Interface
5. Layered System
6. Code on Demand (Optional)

---

## HTTP Methods Covered

### GET

Used to retrieve resources from the server.

### POST

Used to create new resources.

### PUT

Used to update existing resources completely.

### PATCH

Used to update resources partially.

### DELETE

Used to remove resources.

### OPTIONS

Used to discover supported operations.

### HEAD

Used to retrieve response headers without the response body.

---

## Framework Features

* REST Assured BDD Syntax
* Request and Response Validation
* Status Code Validation
* Header Validation
* JSON Path Assertions
* Serialization & Deserialization
* Data-Driven Testing
* Logging & Reporting
* Maven Build Management
* TestNG Execution Support

---

## REST Assured BDD Flow

```java
given()
.when()
.then()
```

### Given

Defines request specifications such as:

* Base URI
* Headers
* Authentication
* Query Parameters
* Request Body

### When

Represents the action performed on the API.

### Then

Contains assertions and validations.

---

## Project Structure

```text
src
├── test
│   ├── java
│   │   ├── tests
│   │   ├── payloads
│   │   ├── utils
│   │   └── base
│   └── resources
│       ├── testdata
│       └── config

pom.xml
testng.xml
README.md
```

---

## Maven Commands

### Clean Project

```bash
mvn clean
```

### Compile Project

```bash
mvn compile
```

### Execute Tests

```bash
mvn test
```

### Generate Reports

```bash
mvn allure:report
```

---

## Test Scenarios Covered

* Create User
* Get User Details
* Update User Details
* Partial Update User
* Delete User
* Validate Response Status Codes
* Validate Response Body
* Validate Headers
* Validate JSON Schema
* Authentication Testing

---

## API Validations

### Status Code Validation

```java
.then()
.statusCode(200);
```

### Response Body Validation

```java
.then()
.body("id", equalTo(1));
```

### Header Validation

```java
.then()
.header("Content-Type", containsString("application/json"));
```

---

## Data-Driven Testing (DDT)

The framework supports Data-Driven Testing using:

* CSV Files
* JSON Files
* Excel Files

This enables execution of the same test with multiple datasets.

---

## Reporting

The framework supports detailed execution reports using:

* TestNG Reports
* Allure Reports

Reports include:

* Pass/Fail Status
* Execution Summary
* Test Logs
* Request & Response Details

---

## Author

**Lokesh**

QA Engineer | API Test Automation Enthusiast

Currently learning and implementing API Automation using REST Assured, Java, Maven, and TestNG through the ATB12x Program.

---

**Happy Testing!**

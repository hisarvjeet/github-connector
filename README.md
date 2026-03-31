# GitHub Connector (Spring Boot)

## Overview

This project is a **GitHub Cloud Connector** built using Spring Boot.
It integrates with the GitHub REST API and provides secure endpoints to perform operations like:

* Fetch user repositories
* Create issues in a repository

The project demonstrates:

* External API integration
* Authentication handling
* Clean architecture
* DTO validation
* Logging
* Swagger API documentation

---

## Tech Stack

* Java 21
* Spring Boot 3
* Spring Security (Basic Auth)
* Spring Validation
* RestTemplate (API integration)
* Swagger (SpringDoc OpenAPI)
* Maven

---

## Authentication

This project uses **HTTP Basic Authentication**.

### Credentials (configured in application.yml):

```
username: admin
password: admin@123
```

👉 All APIs require authentication except Swagger UI.

---

## Features

### 1. Fetch Repositories

Get all repositories of a GitHub user.

### 2. Create Issue

Create a new issue in a GitHub repository.

### 3. Swagger UI

Interactive API documentation with "Try it out" feature.

### 4. Validation

DTO validation using regex and annotations.

### 5. Logging

Request-level logging using SLF4J.

### 6. CORS Support

Configured via application.yml and SecurityConfig.

---

## Setup Instructions

### 1. Clone Repository

```
git clone https://github.com/YOUR_USERNAME/github-connector.git
cd github-connector
```

---

### 2. Configure GitHub Token

Update `application-dev.yml`:

```
github:
  token: YOUR_GITHUB_PERSONAL_ACCESS_TOKEN 
```

👉 Generate token from GitHub → Settings → Developer Settings → Tokens

---

### 3. Run Application

```
mvn spring-boot:run
```

OR

```
java -jar target/github-connector.jar
```

---

## API Endpoints

### Get Repositories

```
GET /v1/api/github/repos/{username}
```

**Example:**

```
GET http://localhost:8080/api/github/repos/octocat
```

---

### 🔹 Create Issue

```
POST /v1/api/github/create-issue
```

**Request Body:**

```
{
  "owner": "your-username",
  "repo": "repo-name",
  "title": "Issue title",
  "body": "Issue description"
}
```

---

## Swagger Documentation

Open in browser:

```
http://localhost:8080/swagger-ui/index.html
```

👉 Click **Authorize** and enter credentials to test APIs.

---

## Profiles (Dev & Prod)

This project supports environment-based configuration:

* `application-dev.yml`
* `application-prod.yml`

### Run with profile:

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

---

## Project Structure

```
config        → Security & Swagger config
controller    → REST endpoints
service       → Business logic
dto           → Request validation
exception     → Global exception handling
util          → Response wrapper
```

---

## Highlights

* Used Spring Security for request-level authentication
* Implemented DTO validation with regex
* Integrated external REST APIs (GitHub)
* Used layered architecture (Controller → Service → Config)
* Handled global exceptions
* Implemented Swagger for API documentation

---

## Future Enhancements

* JWT Authentication
* OAuth2 GitHub login
* Pagination support
* Caching (Redis)
* Docker deployment

---

## Author

Sarvjeet Kumar

---

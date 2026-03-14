# Library Management System

A Spring Boot MVC application demonstrating a simple library management system with REST API endpoints for managing books.

## Project Overview

This is an educational Spring Boot project built to illustrate MVC (Model-View-Controller) architecture patterns. It provides REST API endpoints to manage and query a library's book collection.

## Features

- **Book Management**: Access and manage a collection of books
- **Search Functionality**: Search books by title or retrieve by ID
- **REST API**: Simple RESTful API endpoints for library operations
- **In-Memory Database**: H2 database for data persistence

## Prerequisites

- **Java 21** 
- **Maven 3.6+**
- No external database required (uses H2 in-memory database)

## Technology Stack

- **Spring Boot** 4.0.2
- **Spring Web MVC**
- **Spring Data JPA**
- **Thymeleaf** (Template Engine)
- **H2 Database**
- **Maven**
- **Java 21**

## Build & Run

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:9091` by default.

## API Endpoints

All endpoints are prefixed with `/library`:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/welcome` | Welcome message |
| GET | `/count` | Get total number of books |
| GET | `/price` | Get average book price |
| GET | `/books` | Get all books |
| GET | `/book/{id}` | Get book by ID |
| GET | `/search?title={title}` | Search book by title |

### Example Requests

```bash
# Welcome message
curl http://localhost:9091/library/welcome

# Get all books
curl http://localhost:9091/library/books

# Get book by ID (0-indexed)
curl http://localhost:9091/library/book/0

# Search for a book
curl "http://localhost:9091/library/search?title=Money%20Mind"

# Get total books count
curl http://localhost:9091/library/count

# Get book price
curl http://localhost:9091/library/price
```

## Project Structure

```
LibraryManagmentSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/LibraryManagmentSystem/
│   │   │       ├── LibraryController.java       # REST Controller with API endpoints
│   │   │       ├── LibraryManagmentSystemApplication.java  # Spring Boot entry point
│   │   │       └── ServletInitializer.java      # Web servlet configuration
│   │   └── resources/
│   │       ├── application.properties           # Application configuration
│   │       ├── static/                         # Static resources (CSS, JS, images)
│   │       └── templates/                      # Thymeleaf templates
│   └── test/
│       └── java/
│           └── com/LibraryManagmentSystem/
│               └── LibraryManagmentSystemApplicationTests.java
├── pom.xml                                    # Maven project configuration
└── README.md                                  # This file
```

## Configuration

Application properties can be configured in `src/main/resources/application.properties`.

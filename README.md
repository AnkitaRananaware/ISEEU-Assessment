# ISEEU-Assessment
# Library Management System API

## Overview
The **Library Management System API** is a RESTful application built with Spring Boot, designed to digitize the operations of a small library. The system allows users to register, borrow/return books, and track their borrowing history. Admins can manage the library inventory.

---

## Features

### User Management
- Users can **register** and **log in**.
- Authentication handled securely using **Basic Auth** (Spring Security Basic Auth).
- User roles:
  - **USER**: Can borrow and return books.
  - **ADMIN**: Can add, update, and remove books.

### Book Management
- Admins can:
  - Add new books.
  - Update book details.
  - Remove books from the library.
- Users can:
  - View all available books.
  - Search books by **title** or **author**.
  - Check book availability.

### Borrowing & Returning
- Users can borrow a book if it is available.
- Borrowing a book decreases its availability.
- Users can return borrowed books.
- Each user has a **borrow history** tracking all borrowed and returned books.

---

## Technical Stack
- **Framework**: Spring Boot
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA
- **Security**: Spring Security (Basic Auth)
- **API Style**: REST with JSON responses
- **Testing**: JUnit for unit testing

---

## API Endpoints

### Authentication
| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/auth/register` | POST | Register a new user |
| `/api/auth/login` | POST | Login user and get JWT token |

### Book Management
| Endpoint | Method | Role | Description |
|----------|--------|------|-------------|
| `/api/books` | GET | USER/ADMIN | View all books |
| `/api/books` | POST | ADMIN | Add a new book |
| `/api/books/{id}` | PUT | ADMIN | Update book details |
| `/api/books/{id}` | DELETE | ADMIN | Remove a book |

### Borrowing
| Endpoint | Method | Role | Description |
|----------|--------|------|-------------|
| `/api/borrow` | POST | USER | Borrow a book |
| `/api/return` | POST | USER | Return a borrowed book |
| `/api/history` | GET | USER | View borrow/return history |

---

## Getting Started

### Prerequisites
- Java 17+ or 21+
- Maven
- IDE (IntelliJ, Eclipse, VS Code)
- Postman or similar API testing tool

### Running the Application
1. Clone the repository:
   ```bash
   git clone https://github.com/AnkitaRananaware/ISEEU-Assessment.git
2. GO to respective folder 
   cd library-management-system
3. Do Maven clean install
    mvn clean install
4. Run Spring boot application
    java -jar target/library-management-0.0.1-SNAPSHOT.jar

5.Verify the application is running
  GET -- http://localhost:8081/test 

6. Access H2 Database Console
  URL: http://localhost:8081/h2-console
  JDBC URL: jdbc:h2:mem:libraryDevDB
  Username: sa
  Password: (leave blank)





   

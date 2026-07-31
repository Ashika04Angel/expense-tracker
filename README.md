Smart Expense Tracker API

A RESTful API built with Java 21 and Spring Boot to manage personal expenses. The application allows users to add, view, filter, calculate, and delete expenses. Data is stored in memory, so no database setup is required.

Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense
- Input validation
- Global exception handling
- Swagger/OpenAPI documentation
- Unit tests using JUnit 5

 Tech Stack

- Java 21
- Spring Boot 3.2.4
- Maven
- Spring Web
- Spring Validation
- SpringDoc OpenAPI (Swagger)
- JUnit 5

 Project Structure


expense-tracker/
│── README.md
│── AI_NOTES.md
│── pom.xml
│── src/


## Installation

Clone the repository:

```bash
git clone <repository-url>
```

Move into the project:

```bash
cd expense-tracker
```

Install dependencies:

```bash
mvn clean install
```
 Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```
http://localhost:8080
```

 Run the Tests

```bash
mvn test
```

Swagger Documentation

```
http://localhost:8080/swagger-ui/index.html
```

API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /expenses | Add an expense |
| GET | /expenses | View all expenses |
| GET | /expenses/category/{category} | Filter expenses by category |
| GET | /expenses/total | Calculate total expenses |
| GET | /expenses/total/{category} | Calculate total by category |
| DELETE | /expenses/{id} | Delete an expense |

 Notes

- Data is stored in memory and is cleared whenever the application restarts.
- No database is required.
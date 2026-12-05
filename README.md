# First Java CRUD – REST API Extension

## Student Information

- Name: Saliha Zeynep Cire
- Student ID: 74149
- Course: Team Project – IT
- Version: 1.0.0

## Project Description

This project extends the original Java CRUD application with a REST API using Spring Boot. Users can create, read, update, delete and filter customers.

The Vaadin graphical user interface and the REST API share the same H2 in-memory database.

## Technologies

- Java 21 (tested with JDK 25)
- Spring Boot
- Spring Data JPA
- Vaadin
- H2 Database
- Maven
- Git and GitHub

## How to Run

Clone the repository:

```bash
git clone https://github.com/vistula-team-project-74149/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
```

Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

Open the graphical interface:

http://localhost:8081

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create a customer |
| PUT | /api/customers/{id} | Update a customer |
| DELETE | /api/customers/{id} | Delete a customer |
| GET | /api/customers?name=John | Filter customers |
| GET | /api/info | Application information |
| GET | /api/customers/statistics | Customer statistics |

## HTTP Status Codes

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

## Example API Requests

Get all customers:

```powershell
curl.exe -i http://localhost:8081/api/customers
```

Create a customer:

```powershell
Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8081/api/customers" -Method POST -ContentType "application/json" -Body '{"firstName":"John","lastName":"Smith"}'
```

Get customer by ID:

```powershell
curl.exe -i http://localhost:8081/api/customers/1
```

Update a customer:

```powershell
Invoke-WebRequest -UseBasicParsing -Uri "http://localhost:8081/api/customers/1" -Method PUT -ContentType "application/json" -Body '{"firstName":"John","lastName":"Brown"}'
```

Filter customers:

```powershell
curl.exe -i "http://localhost:8081/api/customers?name=John"
```

Delete a customer:

```powershell
curl.exe -i -X DELETE http://localhost:8081/api/customers/1
```

Application information:

```powershell
curl.exe -i http://localhost:8081/api/info
```

Customer statistics:

```powershell
curl.exe -i http://localhost:8081/api/customers/statistics
```

Example statistics response:

```json
{
    "totalCustomers": 1,
    "contributorStudentId": "73841"
}
```

The customer count is calculated dynamically using the repository.

## Team Collaboration

Partner: Eyup Yahya Suzen (73841)

Both students contributed a statistics endpoint to their partner's repository using GitHub Pull Requests.

Merged Pull Requests:

- https://github.com/vistula-team-project-74149/First-Java-CRUD-REST/pull/1
- https://github.com/vistula-team-project-73841/First-Java-CRUD-REST/pull/1

## Testing and Documentation

Test screenshots are available in the `doc` directory.

The documentation covers application startup, CRUD operations, customer filtering, error responses, shared application data and customer statistics.

## Database

The application uses an H2 in-memory database. Customer data is reset when the application restarts.

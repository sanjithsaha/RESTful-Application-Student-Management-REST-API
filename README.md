# Student Management REST API

Spring Boot 3.3.5, Java 17+, Maven. Data is kept in memory and resets on restart.

**Author:** Sanjith Saha (IT24044), ICT, MBSTU

## Run
In IntelliJ IDEA: open the folder, wait for Maven to download, then run `StudentApiApplication`.
With Maven installed: `mvn spring-boot:run`. Tests: `mvn test`.

Server: http://localhost:8080

## Endpoints
| Method | URL | Success | Errors |
|---|---|---|---|
| POST | /api/students | 201 | 400, 409 |
| GET | /api/students (optional `?department=ICT`) | 200 | |
| GET | /api/students/{id} | 200 | 400, 404 |
| PUT | /api/students/{id} | 200 | 400, 404, 409 |
| DELETE | /api/students/{id} | 200 | 400, 404 |

## Layers
Controller (HTTP) → Service (rules) → Repository (storage)

## Testing with Postman
Import `StudentAPI.postman_collection.json` and run the requests from top to bottom.

# Java Springboot Rest API

This project is built using these libs:
- Java 21
- Spring-boot
- H2 Database
- Lombok
- Flyway

## Development server

To start the app, run:

```bash
mvnw clean spring-boot:run
```

The service is running on port 8080 (`http://localhost:8080/`)

To run the unit test, run:

```bash
mvnw test
```

## Endpoints
- Get states: 
GET http://localhost:8080/resources/states
- Get state detail:
GET http://localhost:8080/resources/states/{stateId}
- Get patient detail
GET http://localhost:8080/patients/{patientId}
- Create a patient
POST http://localhost:8080/patients
```json
{
    "patientId": "",
    "firstName": "",
    "lastName": "",
    "dateOfBirth": "yyyy-MM-dd",
    "gender": "{F/M}",
    "address": "",
    "suburbId": 1, //taken from GET http://localhost:8080/resources/states/{stateId}
    "postcode": "",
    "phoneNumber":""
}
```
- Edit patient: 
PUT http://localhost:8080/patients
```json
{
    "id": 34,
    "patientId": "",
    "firstName": "",
    "lastName": "",
    "dateOfBirth": "yyyy-MM-dd",
    "gender": "{F/M}",
    "address": "",
    "suburbId": 1, //taken from GET http://localhost:8080/resources/states/{stateId}
    "postcode": "",
    "phoneNumber":""
}
```
- Get patients: GET http://localhost:8080/patients/search?patientId=&name=&page=0&size=10&sort=patientId,desc
- Delete a patient: DELETE http://localhost:8080/patients/{patientId}
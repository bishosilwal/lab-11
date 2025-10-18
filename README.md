# ADS Dental Surgeries Appointments Management System

A Spring Boot RESTful Web API for managing patients and their addresses in the ADS Dental Surgeries system.

## Project Structure

This project follows the standard Spring Boot layered architecture:

- **Controller Layer**: REST endpoints for patient and address management
- **Service Layer**: Business logic implementation
- **Repository Layer**: Data access layer using Spring Data JPA
- **Model Layer**: JPA entities for Patient and Address
- **DTO Layer**: Request/Response objects for API communication

## API Endpoints

### Patient Endpoints

1. **GET** `/adsweb/api/v1/patients` - Get all patients sorted by last name
2. **GET** `/adsweb/api/v1/patients/{patientId}` - Get patient by ID
3. **POST** `/adsweb/api/v1/patients` - Create a new patient
4. **PUT** `/adsweb/api/v1/patient/{patientId}` - Update patient by ID
5. **DELETE** `/adsweb/api/v1/patient/{patientId}` - Delete patient by ID
6. **GET** `/adsweb/api/v1/patient/search/{searchString}` - Search patients by any field

### Address Endpoints

7. **GET** `/adsweb/api/v1/addresses` - Get all addresses sorted by city

## Database Configuration

The application is configured to connect to a MySQL database:
- Database: `cs489-apsd-ads-db`
- Username: `cs489-apsd-ads-db-sys`
- Password: `test1234`

## Running the Application

1. Ensure MySQL is running and the database exists
2. Run the application using: `./mvnw spring-boot:run`
3. The application will start on `http://localhost:8080`

## Testing with Postman

Use the provided endpoints to test the API functionality. Make sure to:
1. Set appropriate headers (Content-Type: application/json for POST/PUT)
2. Include valid JSON in request bodies for POST/PUT operations
3. Use valid patient IDs for GET/PUT/DELETE operations

## Example JSON for Patient Creation

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "555-1234",
  "email": "john.doe@email.com",
  "dateOfBirth": "1990-01-15",
  "primaryAddress": {
    "street": "123 Main St",
    "city": "New York",
    "state": "NY",
    "zipCode": "10001"
  }
}
```

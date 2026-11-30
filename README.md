# Device Registry REST API

## Project Description

Device Registry is a REST API application that allows users to manage registered devices through HTTP requests. The application uses Spring Boot and MySQL to validate, store, and retrieve device information.

## Features

- Register a new device.
- Display all registered devices.
- Search for a device using its ID.
- Validate required fields.
- Reject unsupported device types.
- Prevent duplicate device IDs, regardless of letter case.
- Store device information permanently in a MySQL database.
- Monitor application health through Spring Boot Actuator.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Apache Maven
- Spring Data JPA
- MySQL
- Flyway
- REST API
- JUnit
- Git and GitHub
- Postman

## Database

The application uses a MySQL database named `device_registry_test`.

The `devices` table stores:

- `device_code`: Device identifier (Primary Key).
- `device_name`: Device name.
- `device_type`: Device type (RFID, IO, or CAMERA).

Flyway manages database migrations. The migration files are located in:

`src/main/resources/db/migration/`

Flyway automatically executes pending migrations when the application starts and creates the required database table.

## Setup Instructions

### 1. Install the Requirements

Install:

- Java JDK 21
- Apache Maven
- Git
- MySQL

### 2. Clone the Repository

```bash
git clone https://github.com/Layan-owera/device_registry_console.git
```

### 3. Open the Project

Open the cloned project using IntelliJ IDEA.

### 4. Create the Database

Create the MySQL database using a MySQL account that has permission to create databases:

```sql
CREATE DATABASE device_registry_test;
```

The application user must have permission to access this database.

### 5. Configure Environment Variables

Set the following environment variables with your MySQL credentials.

**Windows CMD:**

```cmd
set DB_USERNAME=your_mysql_username
set DB_PASSWORD=your_mysql_password
```

Replace the example values with your own credentials.

These variables must be configured in the same terminal session used to run the application, or in the IntelliJ IDEA run configuration.

### 6. Build and Run the Application

Open CMD inside the project directory and build the project:

```bash
mvn clean package
```

Run the application using IntelliJ IDEA by running the `DeviceRegistryApplication` main class, or use:

```bash
mvn spring-boot:run
```

Make sure the environment variables are configured before starting the application.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/devices` | Register a new device |
| GET | `/api/devices` | Retrieve all devices |
| GET | `/api/devices/{id}` | Retrieve a device by ID |
| GET | `/actuator/health` | Check application health |

### Register a Device

**POST** `/api/devices`

Example JSON request:

```json
{
  "deviceCode": "CAM-001",
  "deviceName": "Gate Camera",
  "deviceType": "CAMERA"
}
```

Expected response: `201 Created`

### Retrieve All Devices

**GET** `/api/devices`

Returns the registered devices or an empty list if no devices exist.

Expected response: `200 OK`

### Retrieve a Device by ID

**GET** `/api/devices/CAM-001`

Returns the requested device if it exists.

- `200 OK`: Device found.
- `404 Not Found`: Device does not exist.

### Error Handling

The API handles invalid requests using appropriate HTTP status codes:

- `400 Bad Request`: Required fields are empty or the device type is invalid.
- `404 Not Found`: Requested device does not exist.
- `409 Conflict`: Device ID already exists.
## Postman Collection

The project includes a Postman collection file:

`Device Registry REST API.postman_collection.json`

To test the API:

1. Start the Spring Boot application.
2. Open Postman.
3. Click Import.
4. Select the Postman collection JSON file.
5. Send the available requests to test the API endpoints.

The collection includes requests for device registration, retrieving devices, validation errors, duplicate device IDs, and application health.
## Testing

The application was tested manually using Postman and automatically using JUnit.

### Automated Testing Results

Three automated tests were executed successfully:

- Service test for unsupported device types.
- Service test for duplicate device IDs.
- API integration test for registering a device through the REST API.

**Test execution command:**

```bash
mvn clean test
```

**Result:** All 3 tests passed successfully.

### Manual API Testing

The following scenarios were tested using Postman:

- Registering a valid device.
- Retrieving all registered devices.
- Searching for an existing device.
- Searching for a non-existing device.
- Registering a device with empty required fields.
- Attempting to register a duplicate device ID.
- Checking application health.
- Verifying that device data persists after restarting the application.
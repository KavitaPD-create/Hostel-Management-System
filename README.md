# Hostel Management System

A web-based **Hostel Management System** built using Spring Boot 3.5, Java 21, Spring Data JPA, and MySQL 8. It provides a Bootstrap 5 dashboard to manage hostel student registrations, room details, and fee payments.

The frontend is served directly by the Spring Boot application, so you can access the dashboard and REST API from the same application.

## Features

- **Student Management**
  - Register new hostel students.
  - View all registered students.
  - Update student information.
  - Delete student records.
  - Search students by name.

- **Room Management**
  - Store and manage student room numbers.
  - Retrieve students by room number.

- **Fee Management**
  - Record total hostel fees.
  - Track fees paid by each student.
  - Automatically calculate pending fees.
  - View total fees, collected fees, and pending fees.

- **Dashboard**
  - Bootstrap 5 responsive interface.
  - Student registration form.
  - Student records table.
  - Fee summary cards.
  - Search, edit, delete, and refresh functionality.

- **REST API**
  - RESTful endpoints for student management.
  - JSON request and response handling.
  - Input validation using Jakarta Validation.

## Technologies Used

### Backend
- Java 21
- Spring Boot 3.5.0
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript
- Bootstrap 5
- Fetch API

### Database
- MySQL 8
- H2 Database (optional development profile)

## Project Structure

```text
Hostel-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hostel/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── HostelManagementSystemApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── api-guide.html
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       ├── app.js
│   │       │       └── api-guide.js
│   │       │
│   │       ├── application.properties
│   │       └── application-h2.properties
│   │
├── pom.xml
├── Dockerfile
└── README.md
```

*Note: The exact package folders may vary depending on your source code.*

## Requirements

Before running the project, install:

- Java Development Kit (JDK) 21
- Apache Maven
- MySQL Server 8 (for MySQL mode)
- STS / Eclipse / IntelliJ IDEA / VS Code (optional)

Verify Java and Maven:

```bash
java -version
mvn -version
```

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/KavitaPD-create/Hostel-Management-System.git
```

Navigate into the project directory:

```bash
cd Hostel-Management-System/Hostel_Management_System
```

### 2. Configure MySQL

Start your MySQL server.

The application uses the following default database configuration:

| Property | Default Value |
|---|---|
| Database | `hostel_management_db` |
| Username | `root` |
| Password | `root` |
| Port | `3306` |

The database is created automatically if the configured MySQL user has permission to create databases.

If necessary, create it manually:

```sql
CREATE DATABASE hostel_management_db;
```

### 3. Configure Database Credentials

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hostel_management_db?createDatabaseIfNotExist=true
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:root}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Change the username and password according to your MySQL configuration.

You can also provide credentials through environment variables:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

**Important:** Never commit real database passwords or other secrets to a public GitHub repository.

### 4. Run the Application

**Option A: Using STS / Eclipse**

1. Open STS or Eclipse.
2. Select **File → Import → Existing Maven Projects**.
3. Select the project folder.
4. Wait for Maven dependencies to download.
5. Open `HostelManagementSystemApplication.java`.
6. Run it as a Java Application or Spring Boot App.

**Option B: Using Terminal**

Run:

```bash
mvn clean install
```

Then:

```bash
mvn spring-boot:run
```

### 5. Open the Application

Once the application starts successfully, open:

**Dashboard:** http://localhost:8080/

**API Guide:** http://localhost:8080/api-guide.html

Open the dashboard through the Spring Boot URL rather than double-clicking `index.html`.

## Running Without MySQL (H2 Database)

The project also supports H2 in-memory database mode.

Run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Or configure the active profile:

```properties
spring.profiles.active=h2
```

The H2 profile uses an in-memory database, so records are not permanently stored. Data may be lost when the application restarts.

## REST API Documentation

**Base URL:**

```text
/api/v1/hostel-students
```

The API accepts and returns JSON.

### Available Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/hostel-students` | Add a new student |
| GET | `/api/v1/hostel-students` | Get all students |
| GET | `/api/v1/hostel-students/{id}` | Get student by ID |
| PUT | `/api/v1/hostel-students/{id}` | Update student |
| DELETE | `/api/v1/hostel-students/{id}` | Delete student |
| GET | `/api/v1/hostel-students/search?name={name}` | Search students by name |
| GET | `/api/v1/hostel-students/room/{room}` | Get students by room number |
| GET | `/api/v1/hostel-students/summary` | Get fee and student summary |

### Add Student

**Request:**

```http
POST /api/v1/hostel-students
Content-Type: application/json
```

**JSON Body:**

```json
{
  "studentName": "Rahul Sharma",
  "roomNumber": "101",
  "admissionDate": "2026-01-15",
  "totalFees": 50000,
  "feesPaid": 20000
}
```

### Get All Students

```http
GET /api/v1/hostel-students
```

### Get Student by ID

```http
GET /api/v1/hostel-students/1
```

### Update Student

```http
PUT /api/v1/hostel-students/1
Content-Type: application/json
```

**JSON Body:**

```json
{
  "studentName": "Rahul Sharma",
  "roomNumber": "102",
  "admissionDate": "2026-01-15",
  "totalFees": 50000,
  "feesPaid": 30000
}
```

### Delete Student

```http
DELETE /api/v1/hostel-students/1
```

### Search Students

```http
GET /api/v1/hostel-students/search?name=Rahul
```

### Get Students by Room

```http
GET /api/v1/hostel-students/room/101
```

### Get Dashboard Summary

```http
GET /api/v1/hostel-students/summary
```

The summary endpoint provides student count and fee information.

## Fee Calculation

Pending fees are calculated automatically:

```text
Pending Fees = Total Fees - Fees Paid
```

Example:

```text
Total Fees    = ₹50,000
Fees Paid     = ₹20,000
Pending Fees  = ₹30,000
```

The dashboard displays total hostel fees, fees collected, and pending fees.

## Deployment

The application can be deployed to platforms that support Java or Docker, such as Render.

This repository includes a Dockerfile for containerized deployment.

For a Render deployment:

1. Push the project to GitHub.
2. Create a new Web Service on Render.
3. Connect the GitHub repository.
4. Select Docker as the runtime.
5. Set the project root directory to `Hostel_Management_System` if your code is inside that folder.
6. Set the Dockerfile path relative to the root directory.
7. Add the environment variable:

```text
SPRING_PROFILES_ACTIVE=h2
```

8. Deploy the application.

**Deployment note:** H2 in-memory storage is suitable for testing and demonstrations, but it is not persistent. For production, configure a persistent database such as MySQL or PostgreSQL and provide the appropriate database connection settings.

## Troubleshooting

**1. MySQL connection error**

- Check that MySQL is running.
- Verify database credentials.
- Confirm that MySQL is listening on port `3306`.
- Ensure the database user has the required permissions.

**2. Port 8080 already in use**

Stop the other application using port 8080 or configure another server port.

**3. Maven dependency errors**

Run:

```bash
mvn clean install -U
```

**4. Dashboard cannot connect to backend**

- Start the Spring Boot application.
- Open the dashboard through the application URL.
- Verify that the REST API is accessible.
- When deployed, ensure the frontend uses relative API paths so it communicates with the same server.

**5. Data disappears after restart**

This is expected when using the H2 in-memory profile. Use a persistent database for permanent storage.

## Future Improvements

- Admin authentication and authorization.
- Room availability and allocation management.
- Student check-in and check-out.
- Payment history and receipts.
- Reports and analytics.
- Database-backed user management.

## Author

**KavitaPD-create**

GitHub Repository:  
https://github.com/KavitaPD-create/Hostel-Management-System

## License

This project is available for learning, educational, and personal development purposes. Add a formal license file if you want to specify permissions for reuse and distribution.

<img width="1892" height="980" alt="webpage" src="https://github.com/user-attachments/assets/b0d1461f-ba3d-46dc-ac88-464724afe8dd" />
<img width="1892" height="973" alt="update_student" src="https://github.com/user-attachments/assets/42bf9bc3-2f06-44ba-9d9e-1d2f88d178f2" />
<img width="1867" height="965" alt="getby_id" src="https://github.com/user-attachments/assets/a92c3be2-2a4d-4e30-b86d-0b8e2843d30c" />
<img width="1917" height="811" alt="delete_student" src="https://github.com/user-attachments/assets/6400c566-b35d-4070-8766-1c0a5b2dd651" />
<img width="1907" height="977" alt="add_student" src="https://github.com/user-attachments/assets/a524c0d6-120f-4d5d-b302-3c00cead625d" />
<img width="1917" height="265" alt="search_by_name" src="https://github.com/user-attachments/assets/bbcac76e-c173-4698-aeeb-721f43fd3f6b" />

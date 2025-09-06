# Car Brands API

A RESTful API for managing car brands built with Java Spring Boot and MongoDB.

## 🚀 Features

- **Complete CRUD Operations**: Create, Read, Update, and Delete car brands
- **Search Functionality**: Search car brands by name, country, and founding year
- **Data Validation**: Input validation with proper error handling
- **MongoDB Integration**: NoSQL database for flexible data storage
- **RESTful Design**: Clean and intuitive API endpoints
- **Comprehensive Testing**: Unit tests with high coverage
- **Professional Architecture**: Layered architecture with separation of concerns

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data MongoDB**
- **Maven** for dependency management
- **MongoDB** as the database
- **JUnit 5** for testing
- **Mockito** for mocking in tests

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MongoDB connection (provided connection string is temporary)

## 🏃‍♂️ Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd Sourcr
```

### 2. Build the project

```bash
mvn clean compile
```

### 3. Run tests

```bash
mvn test
```

### 4. Start the application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/v1/car-brands
```

### Endpoints

#### 1. Get All Car Brands
```http
GET /api/v1/car-brands
```

**Optional Query Parameters:**
- `orderBy`: Order results by "name"

**Response:**
```json
[
  {
    "id": "64f1234567890abcdef12345",
    "name": "Toyota",
    "description": "Japanese automotive manufacturer",
    "country": "Japan",
    "foundedYear": 1937,
    "createdAt": "2023-12-01T10:00:00",
    "updatedAt": "2023-12-01T10:00:00"
  }
]
```

#### 2. Get Car Brand by ID
```http
GET /api/v1/car-brands/{id}
```

**Response:**
```json
{
  "id": "64f1234567890abcdef12345",
  "name": "Toyota",
  "description": "Japanese automotive manufacturer",
  "country": "Japan",
  "foundedYear": 1937,
  "createdAt": "2023-12-01T10:00:00",
  "updatedAt": "2023-12-01T10:00:00"
}
```

#### 3. Create New Car Brand
```http
POST /api/v1/car-brands
Content-Type: application/json

{
  "name": "Tesla",
  "description": "American electric vehicle manufacturer",
  "country": "USA",
  "foundedYear": 2003
}
```

**Response:** `201 Created`
```json
{
  "id": "64f1234567890abcdef12346",
  "name": "Tesla",
  "description": "American electric vehicle manufacturer",
  "country": "USA",
  "foundedYear": 2003,
  "createdAt": "2023-12-01T11:00:00",
  "updatedAt": "2023-12-01T11:00:00"
}
```

#### 4. Update Car Brand
```http
PUT /api/v1/car-brands/{id}
Content-Type: application/json

{
  "name": "Tesla Motors",
  "description": "American electric vehicle and clean energy company",
  "country": "USA",
  "foundedYear": 2003
}
```

**Response:** `200 OK`
```json
{
  "id": "64f1234567890abcdef12346",
  "name": "Tesla Motors",
  "description": "American electric vehicle and clean energy company",
  "country": "USA",
  "foundedYear": 2003,
  "createdAt": "2023-12-01T11:00:00",
  "updatedAt": "2023-12-01T12:00:00"
}
```

#### 5. Delete Car Brand
```http
DELETE /api/v1/car-brands/{id}
```

**Response:** `204 No Content`

#### 6. Search Car Brands
```http
GET /api/v1/car-brands/search?name=toy
```

**Response:**
```json
[
  {
    "id": "64f1234567890abcdef12345",
    "name": "Toyota",
    "description": "Japanese automotive manufacturer",
    "country": "Japan",
    "foundedYear": 1937,
    "createdAt": "2023-12-01T10:00:00",
    "updatedAt": "2023-12-01T10:00:00"
  }
]
```

#### 7. Get Car Brands by Country
```http
GET /api/v1/car-brands/country/Japan
```

#### 8. Get Car Brands by Founded Year
```http
GET /api/v1/car-brands/founded-year/1937
```

#### 9. Get Statistics
```http
GET /api/v1/car-brands/stats
```

**Response:**
```json
{
  "totalCount": 25
}
```

#### 10. Check if Car Brand Exists
```http
GET /api/v1/car-brands/exists?name=Toyota
```

**Response:**
```json
{
  "exists": true
}
```

## 🔧 Configuration

The application uses the following configuration in `application.properties`:

- **Server Port**: 8080
- **MongoDB URI**: Configured with the provided connection string
- **Database Name**: car_brands_db
- **Logging**: INFO level for application, DEBUG for MongoDB operations

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

Generate test coverage report:

```bash
mvn jacoco:report
```

The coverage report will be available at `target/site/jacoco/index.html`

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/sourcr/carbrands/
│   │   ├── CarBrandsApplication.java      # Main application class
│   │   ├── controller/
│   │   │   └── CarBrandController.java    # REST endpoints
│   │   ├── service/
│   │   │   └── CarBrandService.java       # Business logic
│   │   ├── repository/
│   │   │   └── CarBrandRepository.java    # Data access layer
│   │   ├── model/
│   │   │   └── CarBrand.java              # Entity model
│   │   └── config/
│   │       └── MongoConfig.java           # MongoDB configuration
│   └── resources/
│       └── application.properties         # Application configuration
└── test/
    └── java/com/sourcr/carbrands/
        └── service/
            └── CarBrandServiceTest.java   # Unit tests
```

## 🔒 Error Handling

The API provides comprehensive error handling:

- **400 Bad Request**: Invalid input data or validation errors
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: Server-side errors

Example error response:
```json
{
  "error": "Car brand with name 'Toyota' already exists"
}
```

## 📝 Data Model

### CarBrand Entity

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | String | Auto-generated | Unique identifier |
| name | String | Yes | Brand name (1-100 characters) |
| description | String | No | Brand description (max 500 characters) |
| country | String | No | Country of origin (max 50 characters) |
| foundedYear | Integer | No | Year the brand was founded |
| createdAt | LocalDateTime | Auto-generated | Creation timestamp |
| updatedAt | LocalDateTime | Auto-updated | Last update timestamp |

## 🚀 Deployment

For production deployment:

1. Update the MongoDB connection string in `application.properties`
2. Set the active profile to `prod`: `-Dspring.profiles.active=prod`
3. Build the application: `mvn clean package`
4. Run the JAR: `java -jar target/car-brands-api-1.0.0.jar`

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 📞 Support

For questions or support, please contact the development team.

---

**Note**: The MongoDB connection string provided is temporary and will expire after 2 hours. For production use, please configure your own MongoDB instance.


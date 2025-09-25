# JSON Demo Spring Boot Project

This project demonstrates JSON serialization and deserialization with flexible POJOs that can handle both known and unknown JSON properties.

## Features
- Flexible POJO with known fields (`a`, `b`) and dynamic properties
- Jackson annotations for automatic JSON handling
- REST endpoints for testing
- Console demos on startup

## How to Run
```bash
# Navigate to project directory
cd json-demo

# Run with Maven
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/json-demo-0.0.1-SNAPSHOT.jar
```

## REST Endpoints
- GET  `/api/json-demo/demo` - Full demonstration
- GET  `/api/json-demo/test-hardcoded` - Test with hardcoded JSONs
- GET  `/api/json-demo/sample` - Get sample data
- POST `/api/json-demo/deserialize` - Test deserialization
- POST `/api/json-demo/serialize` - Test serialization

## Project Structure
```
src/main/java/com/example/jsondemo/
├── JsonDemoApplication.java        (Main application)
├── controller/JsonDemoController.java (REST endpoints)
├── service/JsonDemoService.java     (Business logic)
└── model/InfoData.java             (Flexible POJO)
```

The application automatically runs demos on startup showing how JSON fields are handled!

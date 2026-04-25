# WhatsApp Webhook Spring Boot Application

A complete Spring Boot REST API application for handling WhatsApp message webhooks with proper logging, exception handling, and service layer architecture.

## Features

- ✅ REST API endpoint for receiving WhatsApp messages
- ✅ Message processing with conditional logic
- ✅ Comprehensive logging using SLF4J/Logback
- ✅ Exception handling with global error handler
- ✅ Service layer architecture
- ✅ Model classes with Lombok
- ✅ Ready for local deployment
- ✅ Render deployment instructions included

## Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/demo/
│   │   │       ├── controller/
│   │   │       │   └── WebhookController.java
│   │   │       ├── service/
│   │   │       │   └── WhatsAppService.java
│   │   │       ├── model/
│   │   │       │   ├── MessageRequest.java
│   │   │       │   └── MessageResponse.java
│   │   │       ├── exception/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       └── DemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTests.java
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Technologies Used

- **Spring Boot** 4.0.6
- **Java** 21
- **Maven** Build Tool
- **Lombok** for reducing boilerplate
- **SLF4J & Logback** for logging
- **Spring MVC** for REST endpoints

## Setup & Installation

### Prerequisites

- Java 21 (or higher)
- Maven 3.8.9 or higher
- Git (optional)

### Local Setup

1. **Clone/Navigate to the project:**
   ```bash
   cd demo
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```
   
   Or on Windows using the included wrapper:
   ```bash
   mvnw.cmd clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```
   
   Or:
   ```bash
   mvnw.cmd spring-boot:run
   ```

4. **Verify the application is running:**
   The application will start on `http://localhost:8080`

## API Usage

### Endpoint Details

**POST** `/webhook`

**Content-Type:** `application/json`

### Request Format

```json
{
  "sender": "user123",
  "message": "Hi"
}
```

### Response Format

```json
{
  "reply": "Hello"
}
```

### Message Processing Logic

| Input Message | Response |
|---|---|
| "Hi" | "Hello" |
| "Bye" | "Goodbye" |
| Any other message | "Unknown message" |

*Note: Message comparison is case-insensitive*

## Example Requests

### Using cURL

```bash
# Test with "Hi" message
curl -X POST http://localhost:8080/webhook \
  -H "Content-Type: application/json" \
  -d '{"sender": "user1", "message": "Hi"}'

# Expected Response:
# {"reply":"Hello"}

# Test with "Bye" message
curl -X POST http://localhost:8080/webhook \
  -H "Content-Type: application/json" \
  -d '{"sender": "user2", "message": "Bye"}'

# Expected Response:
# {"reply":"Goodbye"}

# Test with unknown message
curl -X POST http://localhost:8080/webhook \
  -H "Content-Type: application/json" \
  -d '{"sender": "user3", "message": "What time is it?"}'

# Expected Response:
# {"reply":"Unknown message"}
```

### Using Postman

1. **Open Postman** and create a new request
2. **Set Method:** POST
3. **Set URL:** `http://localhost:8080/webhook`
4. **Headers Tab:**
   - Key: `Content-Type`
   - Value: `application/json`
5. **Body Tab (select "raw" and "JSON"):**
   ```json
   {
     "sender": "user1",
     "message": "Hi"
   }
   ```
6. **Click Send**

## Logging

The application uses SLF4J with Logback for comprehensive logging:

- **Log Level:** DEBUG for application package, INFO for others
- **Log Output:** Console and file (`logs/application.log`)
- **Log Pattern:** `yyyy-MM-dd HH:mm:ss - ClassName - Message`

All incoming requests and processing details are logged automatically.

### Log File Location
- **Mac/Linux:** `./logs/application.log`
- **Windows:** `.\logs\application.log`

## Exception Handling

The application includes a global exception handler that:
- Catches all exceptions gracefully
- Returns appropriate HTTP status codes
- Logs error details for debugging
- Provides meaningful error messages

## Configuration

Edit `application.properties` to customize:

```properties
# Server Port
server.port=8080

# Application Name
spring.application.name=WhatsApp Webhook

# Logging Levels
logging.level.root=INFO
logging.level.com.example.demo=DEBUG
```

## Running Tests

```bash
mvn test
```

## Deployment

### Local Deployment

The application is ready to run locally on port 8080.

### Deploy on Render (Free Hosting)

#### Prerequisites
- GitHub account (to push your code)
- Render account (free at https://render.com)

#### Steps to Deploy on Render

1. **Push your code to GitHub:**
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git remote add origin https://github.com/your-username/your-repo.git
   git branch -M main
   git push -u origin main
   ```

2. **Create a Render account:**
   - Go to https://render.com
   - Sign up with your GitHub account

3. **Create a new Web Service:**
   - Click "New +" → "Web Service"
   - Connect your GitHub repository
   - Select your repository

4. **Configure the Service:**
   - **Name:** whatsapp-webhook (or your preferred name)
   - **Environment:** Java
   - **Java Version:** 21
   - **Build Command:** `mvn clean install -DskipTests`
   - **Start Command:** `java -jar target/demo-0.0.1-SNAPSHOT.jar`

5. **Set Environment Variables (if needed):**
   - No required environment variables for this basic app
   - Server port is automatically set by Render

6. **Click "Create Web Service"**

7. **Access your deployed application:**
   - Your app will be available at: `https://your-app-name.onrender.com/webhook`

#### Deployed API Example

Once deployed on Render:

```bash
curl -X POST https://your-app-name.onrender.com/webhook \
  -H "Content-Type: application/json" \
  -d '{"sender": "user1", "message": "Hi"}'
```

#### Notes for Render Deployment
- Render provides a free tier with limitations (spins down after 15 minutes of inactivity)
- For persistent hosting, consider upgrading to a paid plan
- Logs are available in the Render dashboard
- Custom domain can be configured in Render settings

## Troubleshooting

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### Build Issues
- Ensure Java 21 is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Update Maven: `mvn -U clean install`

### Application Won't Start
- Check logs in `logs/application.log`
- Verify all dependencies are downloaded: `mvn dependency:resolve`

## File Descriptions

| File | Purpose |
|---|---|
| `DemoApplication.java` | Main Spring Boot application entry point |
| `WebhookController.java` | REST controller handling POST requests |
| `WhatsAppService.java` | Business logic for message processing |
| `MessageRequest.java` | Model for incoming webhook requests |
| `MessageResponse.java` | Model for webhook responses |
| `GlobalExceptionHandler.java` | Global exception handling |
| `application.properties` | Application configuration |
| `pom.xml` | Maven dependencies and build configuration |

## Maven Commands

```bash
# Build the application
mvn clean install

# Run the application
mvn spring-boot:run

# Run tests
mvn test

# Generate project documentation
mvn site

# Package as JAR
mvn package

# Skip tests during build
mvn clean install -DskipTests
```

## API Response Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request processed successfully |
| 400 Bad Request | Missing required fields in request |
| 500 Internal Server Error | Server error occurred |

## Future Enhancements

- Database integration for storing messages
- User authentication and authorization
- Message queue integration (RabbitMQ, Kafka)
- WebSocket support for real-time messaging
- Advanced NLP for message understanding
- Media file support
- Rate limiting

## Support

For issues or questions:
1. Check the logs in `logs/application.log`
2. Verify your request format matches the API specification
3. Ensure the application is running on the correct port

## License

This project is provided as-is for educational purposes.

---

**Happy Messaging! 🚀**

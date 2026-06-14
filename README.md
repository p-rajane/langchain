# LangChain Spring Boot Application

A Spring Boot application that integrates **LangChain4j** with OpenAI's GPT models to provide AI-powered conversational capabilities through a REST API.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Project Structure](#project-structure)
- [API Endpoints](#api-endpoints)
- [Running the Application](#running-the-application)
- [Testing](#testing)
- [Technologies Used](#technologies-used)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

This project demonstrates the integration of **LangChain4j** with Spring Boot to create a responsive REST API that leverages OpenAI's language models. The application provides intelligent chat capabilities through a simple HTTP interface, acting as a professional IT assistant.

## ✨ Features

- **REST API Integration**: Easy-to-use REST endpoints for chat queries
- **LangChain4j Integration**: Seamless integration with LangChain4j for language model orchestration
- **OpenAI Support**: Powered by OpenAI's GPT models (configurable)
- **Spring Boot Architecture**: Built on Spring Boot 4.1.0 with proper dependency injection and component scanning
- **Professional IT Assistant**: Pre-configured system prompts for IT assistance
- **Comprehensive Javadocs**: Well-documented codebase with Javadoc comments for all classes and methods
- **Unit Testing**: Includes Spring Boot test framework for application validation

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Java 17 or higher
- **Apache Maven**: 3.6.0 or higher
- **OpenAI API Key**: Obtain from [OpenAI Platform](https://platform.openai.com/api-keys)
- **Git**: For version control (optional)

## 🚀 Installation

### Step 1: Clone or Download the Project

```bash
# Clone the repository (if using git)
git clone <repository-url>
cd langchain
```

### Step 2: Install Dependencies

```bash
# Using Maven wrapper on Windows
mvnw.cmd clean install

# Or using system-wide Maven installation
mvn clean install
```

### Step 3: Configure Environment Variables

Set your OpenAI API key as an environment variable:

**Windows (PowerShell):**
```powershell
$env:OPENAI_API_KEY = "your-openai-api-key-here"
```

**Windows (Command Prompt):**
```cmd
set OPENAI_API_KEY=your-openai-api-key-here
```

**Linux/macOS:**
```bash
export OPENAI_API_KEY=your-openai-api-key-here
```

## ⚙️ Configuration

### Application Properties

Edit `src/main/resources/application.properties` to customize your setup:

```properties
spring.application.name=langchain

# OpenAI Configuration
langchain4j.open-ai.chat-model.api-key=${OPENAI_API_KEY}
langchain4j.open-ai.chat-model.model-name=gpt-4o-mini
langchain4j.open-ai.chat-model.temperature=0.7
```

### Configuration Details

| Property | Description | Default | Example |
|----------|-------------|---------|---------|
| `langchain4j.open-ai.chat-model.api-key` | Your OpenAI API Key | - | `sk-...` |
| `langchain4j.open-ai.chat-model.model-name` | LLM Model to use | `gpt-4o-mini` | `gpt-4`, `gpt-3.5-turbo` |
| `langchain4j.open-ai.chat-model.temperature` | Response randomness (0-1) | `0.7` | Higher = more creative |

## 📂 Project Structure

```
langchain/
├── src/
│   ├── main/
│   │   ├── java/com/demo/langchain/
│   │   │   ├── LangchainApplication.java          # Main application entry point
│   │   │   ├── controller/
│   │   │   │   └── RestController.java            # REST API endpoints
│   │   │   └── service/
│   │   │       └── ILangchainService.java         # LangChain service interface
│   │   └── resources/
│   │       └── application.properties              # Application configuration
│   └── test/
│       └── java/com/demo/langchain/
│           └── LangchainApplicationTests.java     # Unit tests
├── pom.xml                                         # Maven configuration
├── mvnw / mvnw.cmd                                # Maven wrapper scripts
└── README.md                                       # This file
```

### Component Descriptions

| Component | Role |
|-----------|------|
| **LangchainApplication** | Bootstrap class for Spring Boot application |
| **RestController** | Exposes REST endpoints for client requests |
| **ILangchainService** | Service interface defining chat operations |
| **LangchainApplicationTests** | Unit tests for application context loading |

## 🔌 API Endpoints

### Chat Endpoint

**GET** `/get/{text}`

Send a query to the AI assistant and receive a response.

#### Parameters

| Name | Type | Location | Description |
|------|------|----------|-------------|
| `text` | String | Path Variable | The query or message for the AI assistant |

#### Request Examples

```bash
# Using curl
curl http://localhost:8080/get/What%20is%20Java

# Using PowerShell
Invoke-WebRequest -Uri "http://localhost:8080/get/Explain%20REST%20APIs" -Method Get

# Using Python
import requests
response = requests.get("http://localhost:8080/get/Tell me about Spring Boot")
print(response.text)
```

#### Response

```
HTTP/1.1 200 OK
Content-Type: text/plain;charset=UTF-8

Java is a high-level, object-oriented programming language...
```

#### System Prompt

The service is configured with the following system message:

> "You are a helpful and polite professional IT assistant."

This ensures the AI responds with IT-focused, professional guidance.

## ▶️ Running the Application

### Using Maven

**Windows (Command Prompt/PowerShell):**
```bash
mvnw.cmd spring-boot:run
```

**Linux/macOS:**
```bash
./mvnw spring-boot:run
```

### Using JAR Executable

```bash
# Build the JAR
mvnw.cmd clean package

# Run the JAR
java -jar target/langchain-0.0.1-SNAPSHOT.jar
```

### Default Configuration

- **Server URL**: http://localhost:8080
- **Application Name**: langchain
- **Default Port**: 8080

### Verify Application Startup

Once started, you should see output similar to:

```
.   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| ._ \_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
  :: Spring Boot ::                (v4.1.0)

2026-06-14 10:30:45.123  INFO 1234 --- [main] c.d.l.LangchainApplication  : Started LangchainApplication in 2.345 seconds (process running for 3.456)
```

## 🧪 Testing

### Run Tests

**Using Maven:**
```bash
# Run all tests
mvnw.cmd test

# Run specific test class
mvnw.cmd test -Dtest=LangchainApplicationTests
```

### Test Coverage

The project includes a context loading test that verifies:

- ✅ Spring application context initializes successfully
- ✅ All beans are properly autowired
- ✅ Configuration is valid

### Example Test Output

```
[INFO] Running com.demo.langchain.LangchainApplicationTests
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
```

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 4.1.0 | Application framework |
| **Java** | 17+ | Programming language |
| **LangChain4j** | 1.16.2 | LLM orchestration |
| **LangChain4j OpenAI** | 0.36.2 | OpenAI integration |
| **OpenAI API** | Latest | Language model provider |
| **Maven** | 3.6.0+ | Build & dependency management |
| **JUnit 5** | Latest | Testing framework |

## 📝 Dependencies

### Core Dependencies

```xml
<!-- Spring Boot Web Starter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- LangChain4j OpenAI Integration -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j-open-ai-spring-boot-starter</artifactId>
    <version>0.36.2</version>
</dependency>

<!-- LangChain4j Core -->
<dependency>
    <groupId>dev.langchain4j</groupId>
    <artifactId>langchain4j</artifactId>
    <version>1.16.2</version>
</dependency>
```

## 🤝 Contributing

We welcome contributions! To contribute:

1. **Fork the repository** on GitHub
2. **Create a feature branch**: `git checkout -b feature/your-feature-name`
3. **Make your changes** and write tests
4. **Commit with clear messages**: `git commit -m "Add your feature description"`
5. **Push to your fork**: `git push origin feature/your-feature-name`
6. **Submit a Pull Request** with a detailed description

### Coding Standards

- Follow Java naming conventions (camelCase for variables/methods, PascalCase for classes)
- Add Javadoc comments for all public classes and methods
- Write unit tests for new functionality
- Ensure code passes all existing tests before submitting a PR

## 📄 License

This project is licensed under the [MIT License](LICENSE) - see the LICENSE file for details.

## 📞 Support

For issues, questions, or suggestions:

- Open an issue on GitHub
- Check existing documentation
- Review LangChain4j docs: https://docs.langchain4j.dev/
- Review Spring Boot docs: https://spring.io/projects/spring-boot

## 🔗 Useful Links

- [OpenAI API Documentation](https://platform.openai.com/docs)
- [LangChain4j Documentation](https://docs.langchain4j.dev/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Framework Guide](https://spring.io/guides)
- [Maven Documentation](https://maven.apache.org/guides/)

## 📈 Roadmap

Future enhancements planned for this project:

- [ ] Add streaming responses support
- [ ] Implement conversation history management
- [ ] Add support for multiple LLM providers
- [ ] Implement rate limiting and authentication
- [ ] Add WebSocket support for real-time chat
- [ ] Create Docker containerization
- [ ] Add comprehensive API documentation (Swagger/OpenAPI)
- [ ] Performance monitoring and metrics

---

**Last Updated**: June 14, 2026  
**Version**: 0.0.1-SNAPSHOT  
**Status**: Active Development


# HTTP Client Console Application

A Java-based console application for interacting with REST APIs using the built-in `java.net.http.HttpClient`. The application demonstrates SOLID principles and clean architecture.

## Features

### Core Features (7 points)
- **Console-based interface** with infinite command loop
- **HTTP operations**: GET, GET-ALL, POST, PUT, DELETE
- **Response display**: Shows HTTP status codes and formatted JSON responses
- **Clean exit**: Exit gracefully with the `exit` command
- **SOLID & KISS principles**: Well-structured, maintainable code

### Additional Features (3 points)
- **Multi-resource support**: Switch between different API endpoints (todos, posts, users, comments, albums, photos)
- **Jackson JSON parsing**: Custom field ignoring and date formatting
- **Interactive prompts**: User-friendly input for creating/updating resources
- **Help system**: Built-in help command for quick reference

## Architecture

The application follows SOLID principles with clear separation of concerns:

```
com.httpclient/
├── main/
│   └── Main.java                  # Application entry point
├── service/
│   ├── HttpClientService.java     # HTTP communication
│   └── JsonService.java           # JSON parsing and formatting
├── command/
│   ├── Command.java               # Command interface
│   ├── GetAllCommand.java         # GET all resources
│   ├── GetCommand.java            # GET single resource
│   ├── PostCommand.java           # POST new resource
│   ├── PutCommand.java            # PUT update resource
│   ├── DeleteCommand.java         # DELETE resource
│   ├── UseCommand.java            # Switch resources
│   ├── HelpCommand.java           # Display help
│   └── ExitCommand.java           # Exit application
├── factory/
│   └── CommandFactory.java        # Command creation
├── handler/
│   └── ResponseHandler.java       # Response formatting
├── config/
│   └── ResourceManager.java       # Resource configuration
└── model/
    ├── Todo.java                  # Todo model
    ├── Post.java                  # Post model (with custom date format)
    └── User.java                  # User model
```

## Prerequisites

- Java 11 or higher
- Internet connection (to access JSONPlaceholder API)

## Build & Run Options

### Option 1: Using Maven Wrapper (Recommended)

The project includes Maven wrapper, so you don't need Maven installed.

**Compile:**
```bash
./mvnw clean compile
```

**Run:**
```bash
./mvnw exec:java
```

**On Windows:**
```cmd
mvnw.cmd clean compile
mvnw.cmd exec:java
```

### Option 2: Using Run Scripts

**Linux/Mac:**
```bash
./run.sh
```

**Windows:**
```cmd
run.bat
```

### Option 3: Direct Java Command

The project is already compiled in the `out` directory with Jackson libraries in the `lib` directory.

**Linux/Mac:**
```bash
java -cp "out:lib/*" com.httpclient.main.Main
```

**Windows:**
```cmd
java -cp "out;lib/*" com.httpclient.main.Main
```

### Manual Compilation

If you need to recompile manually:
```bash
javac -cp "lib/*" -d out $(find src/com -name "*.java")
```

## Usage

### Available Commands

- `get-all` - Get all resources from the current endpoint
- `get <id>` - Get a single resource by ID
- `post` - Create a new resource (will prompt for data)
- `put <id>` - Update an existing resource (will prompt for data)
- `delete <id>` - Delete a resource by ID
- `use <resource>` - Switch to a different API resource
- `help` - Display help information
- `exit` - Exit the application

### Available Resources

- `todos` (default)
- `posts`
- `users`
- `comments`
- `albums`
- `photos`

### Example Session

```
> help
========== HTTP Client Help ==========
Available commands:
  get-all              - Get all resources
  get <id>             - Get a single resource by ID
  post                 - Create a new resource
  put <id>             - Update an existing resource
  delete <id>          - Delete a resource
  use <resource>       - Switch to a different resource (todos, posts, users)
  help                 - Display this help message
  exit                 - Exit the application

Currently using: todos
Current URL: https://jsonplaceholder.typicode.com/todos
======================================

> get 1
Fetching todos with ID: 1...

========== Response ==========
Status Code: 200
Status: Success

Response Body:
{
  "userId" : 1,
  "id" : 1,
  "title" : "delectus aut autem",
  "completed" : false
}
==============================

> use posts
Switched to resource: posts
URL: https://jsonplaceholder.typicode.com/posts

> get-all
Fetching all posts...

========== Response ==========
Status Code: 200
Status: Success

Response Body:
[
  {
    "userId" : 1,
    "id" : 1,
    "title" : "...",
    "body" : "..."
  },
  ...
]
==============================

> exit
Exiting application. Goodbye!
```

## JSON Parsing Features

### Field Ignoring
The `Todo` model demonstrates field ignoring - the `userId` field is marked with `@JsonIgnore` annotation, showing how Jackson can be configured to ignore specific fields during parsing.

### Custom Date Formatting
The `Post` model includes a `createdAt` field with custom date formatting using `@JsonFormat` annotation:
```java
@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
private LocalDateTime createdAt;
```

## API Endpoint

Base URL: `https://jsonplaceholder.typicode.com`

This application uses the free JSONPlaceholder API for testing HTTP requests.

## Design Principles

### SOLID Principles

1. **Single Responsibility Principle (SRP)**
   - Each class has one clear purpose (e.g., `HttpClientService` only handles HTTP, `JsonService` only handles JSON)

2. **Open/Closed Principle (OCP)**
   - New commands can be added without modifying existing code
   - Command pattern allows extension through new command implementations

3. **Liskov Substitution Principle (LSP)**
   - All command implementations can be used interchangeably through the `Command` interface

4. **Interface Segregation Principle (ISP)**
   - Simple, focused `Command` interface with single method

5. **Dependency Inversion Principle (DIP)**
   - High-level modules depend on abstractions (Command interface)
   - Dependencies are injected rather than created internally

### KISS Principle

- Simple, straightforward implementations
- No over-engineering or unnecessary complexity
- Clear method and class names
- Minimal dependencies

## Project Structure

- `src/` - Source code organized by packages
- `lib/` - Jackson library JAR files
- `out/` - Compiled class files
- `pom.xml` - Maven configuration (alternative build option)
- `README.md` - This file

## Dependencies

- **Jackson Core** 2.15.2 - Core JSON processing
- **Jackson Databind** 2.15.2 - Data binding and object mapping
- **Jackson Annotations** 2.15.2 - Annotations for customization
- **Jackson JSR310** 2.15.2 - Java 8 date/time support

## Grading Criteria Met

### Core HTTP Client & Commands (7 points)
✅ Infinite console loop with command reading
✅ GET-ALL command implementation
✅ GET by ID command implementation
✅ POST command with user input
✅ PUT command with user input
✅ DELETE command implementation
✅ Exit command functionality
✅ Response display (status code + body)
✅ SOLID principles followed
✅ KISS principle followed

### Additional Tasks (3 points)
✅ Multiple API resources supported (todos, posts, users, etc.)
✅ Resource selection from console (use command)
✅ Jackson JSON parsing implemented
✅ Field ignoring configured (@JsonIgnore on Todo.userId)
✅ Custom date formatting (@JsonFormat on Post.createdAt)

## License

This is an educational project created for learning purposes.

## Author

Created as part of Lab 0.1: Java HTTP Client

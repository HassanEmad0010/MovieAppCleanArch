# Movie Discovery App - Spring Boot Backend

A Spring Boot REST API that provides movie data from The Movie Database (TMDB) API, converted from the original Flutter application.

## Features

- **Now Playing Movies** - Currently showing in theaters
- **Popular Movies** - Trending/popular movies
- **Top Rated Movies** - Highest rated movies
- **Reactive Endpoints** - Non-blocking reactive programming support
- **Error Handling** - Comprehensive exception handling
- **Health Checks** - Built-in health monitoring

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring WebFlux** - For reactive programming
- **Maven** - Dependency management
- **TMDB API** - Movie data source

## API Endpoints

### Movie Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/movies/now-playing` | Get currently playing movies |
| GET | `/api/movies/popular` | Get popular movies |
| GET | `/api/movies/top-rated` | Get top rated movies |
| GET | `/api/movies/now-playing/reactive` | Get now playing movies (reactive) |
| GET | `/api/movies/popular/reactive` | Get popular movies (reactive) |
| GET | `/api/movies/top-rated/reactive` | Get top rated movies (reactive) |
| GET | `/api/movies/health` | Health check endpoint |

### Health & Monitoring

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/actuator/health` | Application health status |
| GET | `/actuator/info` | Application information |
| GET | `/actuator/metrics` | Application metrics |

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd movie-app
   ```

2. **Build the application**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080`
   - Health Check: `http://localhost:8080/api/movies/health`
   - Now Playing: `http://localhost:8080/api/movies/now-playing`

### Example API Response

```json
[
  {
    "id": 123456,
    "title": "Movie Title",
    "backdropPath": "/backdrop.jpg",
    "overview": "Movie description...",
    "voteAvg": 8.5,
    "genreIds": [28, 12, 16]
  }
]
```

## Configuration

The application uses the following configuration in `application.properties`:

```properties
# Server Configuration
server.port=8080

# TMDB API Configuration
tmdb.api.key=your-api-key-here
tmdb.api.base-url=https://api.themoviedb.org/3
```

## Architecture

The application follows a clean architecture pattern:

- **Controller Layer** - REST endpoints and request handling
- **Service Layer** - Business logic and external API integration
- **Model Layer** - Data models and DTOs
- **Configuration Layer** - Application configuration and beans

## Error Handling

The application includes comprehensive error handling:

- **Global Exception Handler** - Centralized error handling
- **WebClient Exceptions** - External API error handling
- **Runtime Exceptions** - Internal error handling
- **Standardized Error Responses** - Consistent error format

## Development

### Building for Production

```bash
mvn clean package
java -jar target/movie-app-0.0.1-SNAPSHOT.jar
```

### Testing

```bash
mvn test
```

## API Documentation

Once the application is running, you can access:

- **Health Check**: `GET /api/movies/health`
- **Actuator Health**: `GET /actuator/health`
- **Application Info**: `GET /actuator/info`

## License

This project is for educational purposes and demonstrates Spring Boot best practices.
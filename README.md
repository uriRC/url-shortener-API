# URL Shortener API

## Description
REST API for shortening URLs using base62 encoding and the affine cipher to obfuscate URL IDs

## Features

- Shorten a URL 
- Get the original URL by short code
- Update the original URL by short code
- Delete a URL
- Redirect to the original URL using its short code
- Get URL statistics:
  - Number of times accessed
  - Last access date

## Installation

**Prerequisites:** Java 21+, Spring Boot 4.1.2+

```bash
# Clone the repository
git clone https://github.com/uriRC/url-shortener

# Give execution permissions to Maven Wrapper
chmod +x mvnw

# Install dependencies
./mvnw clean install -DskipTests
```

## Usage

```bash
# Start the development server
./mvnw spring-boot:run

# The API will run on:
http://localhost:8080

# Build for production
./mvnw clean package

# Run the generated JAR
java -jar target/url-shortener-0.0.1-SNAPSHOT.jar
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/urls` | Shorten a URL |
| `GET` | `/api/urls/{shortCode}` | Retrieve the original URL and statistics by its short code |
| `PATCH` | `/api/urls/{shortCode}` | Update the original URL by its short code |
| `DELETE` | `/api/urls/{shortCode}` | Delete the original URL by its short code |
| `GET` | `/api/urls/{shortCode}/redirect` | Redirect to the original URL by its short code |

### Shorten a URL

**Request:**

```http
POST /api/urls
Content-Type: application/json
```

**Body:**

```json
{
  "url": "https://www.example.com"
}
```

**Response:**

```json
{
  "url": "https://www.example.com",
  "shortCode": "tyKoa4",
  "timesAccessed": 0,
  "createdAt": "2026-12-27T15:45:09.880342",
  "updatedAt": "2026-12-27T15:45:10.375962",
  "lastAccessedAt": null
}
```
### Retrieve original URL and statistics

**Request:**

```http
GET /api/urls/{shortCode}
Content-Type: application/json
```

**Response:**

```json
{
  "url": "https://www.example.com",
  "shortCode": "tyKoa4",
  "timesAccessed": 0,
  "createdAt": "2026-12-27T15:45:09.880342",
  "updatedAt": "2026-12-27T15:45:10.375962",
  "lastAccessedAt": null
}
```

### Update original URL

**Request:**

```http
PATCH /api/urls/{shortCode}
Content-Type: application/json
```

**Body:**

```json
{
  "url": "https://www.examplenewurl.com"
}
```

**Response:**

```json
{
  "url": "https://www.examplenewurl.com",
  "shortCode": "tyKoa4",
  "timesAccessed": 0,
  "createdAt": "2026-12-27T15:45:09.880342",
  "updatedAt": "2026-12-27T15:45:10.375962",
  "lastAccessedAt": null
}
```

### Delete original URL

**Request:**

```http
DELETE /api/urls/{shortCode}
Content-Type: application/json
```

**Response:** 204 No Content

### Redirect to original URL

**Request:**

```http
GET /api/urls/{shortCode}/redirect
Content-Type: application/json
```

**Response:** 302 Found

### Error Responses

| Status Code | Description |
|-------------|-------------|
| `204` | No Content |
| `400` | Bad Request |
| `404` | URL not found |
| `500` | Internal Server Error |

## Contributing

Contributions are welcome! Please open an issue first to discuss what you'd like to change.

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add some feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

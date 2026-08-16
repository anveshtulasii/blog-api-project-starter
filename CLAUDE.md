# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Run the app (dev mode with hot reload)
./mvnw spring-boot:run

# Build (skip tests)
./mvnw package -DskipTests

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=BlogApiApplicationTests
```

The app starts on `http://localhost:8080`.

## Architecture

This is a minimal Spring Boot 4 REST API with a single controller and no database. All state lives in a static `List<String>` in `BlogController` — it resets on every restart.

**Data model:** Posts are stored as raw `"title:content"` strings (no domain class). The list index is the post ID.

**Single source file of interest:** `src/main/java/com/embarkx/blogapi/BlogController.java` — all endpoints live here.

| Endpoint | Method | Notes |
|---|---|---|
| `/api/posts` | POST | `?title=&content=` params |
| `/api/posts` | GET | Returns full list |
| `/api/posts/{id}` | GET | Index into the list |
| `/api/posts/{id}` | DELETE | Index into the list |
| `/api/posts/validate` | POST | `?content=` param, checks length > 5000 |
| `/api/posts/total` | GET | Hardcoded word count list |

## Known Bugs (documented in Postman collection)

The Postman collection (`BlogAPI.postman_collection.json`) explicitly flags these as bugs — this is a starter project intended for bug-fixing exercises:

1. **No title validation** — empty `title` param is accepted without error
2. **Out-of-bounds crash** — `GET /api/posts/999` throws `IndexOutOfBoundsException` (500)
3. **Delete invalid index crash** — same issue on `DELETE /api/posts/999`
4. **String concatenation in `/total`** — sums `["100","200","300"]` via `+=` producing `"100200300"` instead of `600`

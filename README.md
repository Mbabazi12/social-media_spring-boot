# SocialMedia REST API

A professional social media REST API built with Spring Boot where authors can create and manage posts.

## Tech Stack

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

## Base URL

```
http://localhost:8088
```

## Database Setup

Configure your PostgreSQL credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/SocialMedia
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Run the Project

```bash
mvn spring-boot:run
```

---

## API Endpoints

### Authors — `/api/authors`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/authors` | Create a new author |
| GET | `/api/authors` | Get all authors |
| GET | `/api/authors/{id}` | Get author by ID |
| GET | `/api/authors/username/{username}` | Get author by username |
| GET | `/api/authors/email/{email}` | Get author by email |
| GET | `/api/authors/period?startDate=&endDate=` | Get authors by date range |
| PATCH | `/api/authors/{id}/bio?bio=` | Update author bio |
| PUT | `/api/authors/{id}` | Update author profile |
| DELETE | `/api/authors/{id}` | Delete author |

### Posts — `/api/posts`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/posts` | Create a new post |
| GET | `/api/posts` | Get all posts |
| GET | `/api/posts/{id}` | Get post by ID |
| GET | `/api/posts/author/{authorId}` | Get posts by author |
| PUT | `/api/posts/{id}` | Update post |
| DELETE | `/api/posts/{id}` | Delete post by ID |
| DELETE | `/api/posts/author/{authorId}` | Delete all posts by author |
| DELETE | `/api/posts/period?startDate=&endDate=` | Delete posts by date range |

---

## Request Bodies

### Create Author
```json
{
  "fullName": "Mbabazi Diane",
  "username": "mbabazi",
  "email": "mbabazidiane@gmail.com"
}
```

### Create Post
```json
{
  "title": "My First Post Title Here",
  "content": "This is the content of my post, it needs to be at least fifty characters long.",
  "authorId": 1,
  "visibility": "PUBLIC"
}
```

> `visibility` accepts: `PUBLIC` or `PRIVATE`


## Project Structure

```
src/main/java/com/example/SocialMedia/
├── Controller/
│   ├── AuthorController.java
│   └── PostController.java
├── Dto/
│   ├── CreateAuthorReq.java
│   ├── AuthorRes.java
│   ├── CreatePostReq.java
│   └── PostRes.java
├── Exception/
│   ├── GlobalExceptionHandler.java
│   ├── AuthorNotFoundException.java
│   ├── PostNotFoundException.java
│   ├── DuplicateUsernameException.java
│   └── DuplicateEmailException.java
├── Model/
│   ├── Author.java
│   ├── Post.java
│   └── VisibilityEnum.java
├── Repository/
│   ├── AuthorRepository.java
│   └── PostRepository.java
├── Services/
│   ├── AuthorService.java
│   └── PostService.java
└── SocialMediaApplication.java
```

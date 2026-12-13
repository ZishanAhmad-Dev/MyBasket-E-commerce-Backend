# MyBasket – E-commerce Backend

A REST API for an online store, built with **Spring Boot 4** and **Java 21**. It covers users, JWT login, product catalogue with image upload, categories, shopping cart and orders, backed by **MySQL**.

## Tech stack

| Area        | Technology                                      |
|-------------|-------------------------------------------------|
| Language    | Java 21                                         |
| Framework   | Spring Boot 4.2 (Web MVC, Data JPA, Validation) |
| Security    | Spring Security + JWT (jjwt 0.13)               |
| Database    | MySQL 8 via Hibernate 7                         |
| Mapping     | ModelMapper, Lombok                             |
| Build       | Maven (wrapper included)                        |

## Features

- User registration with validation, and login that returns access and refresh tokens
- Role-based access: `ADMIN` and `NORMAL` users (`@PreAuthorize` on endpoints)
- Products with pagination and sorting, plus image upload and download
- Categories (CRUD, admin only for changes)
- Cart per user, and orders created from the cart
- Order status flow: `PLACED → PACKED → DISPATCHED → DELIVERED`
- Payment methods: `UPI`, `CARD`, `NET_BANKING`, `COD`
- Global exception handling with consistent error and validation responses

## Project structure

```
src/main/java/com/MyBasket/E_commerce/Backend/MyBasket_App
├── config/        Security and app beans (ModelMapper, CORS, password encoder)
├── controller/    REST controllers
├── dto/           Request/response objects
├── entity/        JPA entities and enums
├── exception/     Global exception handler, custom exceptions
├── repository/    Spring Data JPA repositories
├── security/      JWT service, filter, user details, entry point
├── service/       Service interfaces and impl/ classes
└── validation/    Custom validators (e.g. image URL)
```

## Getting started

### Prerequisites

- JDK 21
- MySQL 8 running locally
- Maven, or use the included `mvnw` wrapper

### 1. Create the database

```sql
CREATE DATABASE myBasket;
```

Tables are created automatically on startup (`spring.jpa.hibernate.ddl-auto=update`).

### 2. Configure secrets

Secrets are **not** committed. Provide them in one of two ways.

**Option A – local file (simplest).** Copy the example and fill in your values:

```powershell
Copy-Item src/main/resources/application-secrets.properties.example src/main/resources/application-secrets.properties
```

`application-secrets.properties` is in `.gitignore`.

**Option B – environment variables.**

| Variable                | Purpose                                  | Default                                  |
|-------------------------|------------------------------------------|------------------------------------------|
| `DB_URL`                | JDBC URL                                 | `jdbc:mysql://localhost:3306/myBasket`   |
| `DB_USERNAME`           | MySQL user                               | `root`                                   |
| `DB_PASSWORD`           | MySQL password                           | *(empty)*                                |
| `JWT_SECRET`            | JWT signing key, at least 32 characters  | **required**                             |
| `CLOUDINARY_CLOUD_NAME` | Cloudinary cloud name (optional)         | *(empty)*                                |
| `CLOUDINARY_API_KEY`    | Cloudinary API key (optional)            | *(empty)*                                |
| `CLOUDINARY_API_SECRET` | Cloudinary API secret (optional)         | *(empty)*                                |

### 3. Run

```powershell
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080`.

## Authentication

1. Register: `POST /users`
2. Log in: `POST /api/auth/login` with email and password
3. Send the returned `accessToken` on protected requests:

```
Authorization: Bearer <accessToken>
```

## API reference

Role column: **Public** = no token, **NORMAL** / **ADMIN** = needs that role.

### Auth

| Method | Endpoint          | Role   | Description              |
|--------|-------------------|--------|--------------------------|
| POST   | `/api/auth/login` | Public | Log in, returns tokens   |

### Users

| Method | Endpoint           | Role   | Description     |
|--------|--------------------|--------|-----------------|
| POST   | `/users`           | Public | Register a user |
| GET    | `/users`           | Public | List all users  |
| GET    | `/users/{userId}`  | NORMAL | Get a user      |
| PUT    | `/users/{userId}`  | NORMAL | Update a user   |
| DELETE | `/users/{userId}`  | ADMIN  | Delete a user   |

### Categories

| Method | Endpoint                    | Role   | Description        |
|--------|-----------------------------|--------|--------------------|
| GET    | `/categories`               | Public | List categories    |
| GET    | `/categories/{categoryId}`  | Public | Get a category     |
| POST   | `/categories`               | ADMIN  | Create a category  |
| PUT    | `/categories/{categoryId}`  | ADMIN  | Update a category  |
| DELETE | `/categories/{categoryId}`  | ADMIN  | Delete a category  |

### Products

| Method | Endpoint                        | Role   | Description                       |
|--------|---------------------------------|--------|-----------------------------------|
| GET    | `/products`                     | Public | Paged list (see params below)     |
| GET    | `/products/{productId}`         | Public | Get a product                     |
| POST   | `/products`                     | ADMIN  | Create a product                  |
| PUT    | `/products/{productId}`         | ADMIN  | Update a product                  |
| DELETE | `/products/{productId}`         | ADMIN  | Delete a product                  |
| POST   | `/products/{productId}/image`   | ADMIN  | Upload image (multipart, max 10MB)|
| GET    | `/products/{productId}/image`   | Public | Download the product image        |

Query params for `GET /products`: `page` (default `0`), `size` (default `10`), `sortBy` (**required**, e.g. `title`), `sortDir` (`asc`/`desc`, default `asc`).

### Cart

| Method | Endpoint            | Role   | Description                                   |
|--------|---------------------|--------|-----------------------------------------------|
| GET    | `/carts/{userId}`   | NORMAL | Get the user's cart                           |
| POST   | `/carts/{userId}`   | NORMAL | Add item: `{ "productId": 1, "quantity": 2 }` |

### Orders

| Method | Endpoint                 | Role   | Description                              |
|--------|--------------------------|--------|------------------------------------------|
| POST   | `/orders`                | NORMAL | Create order from cart: `{ "userId": 1 }`|
| GET    | `/orders/{orderId}`      | Auth   | Get an order                             |
| GET    | `/orders/user/{userId}`  | ADMIN  | List a user's orders                     |

## Example requests

Register:

```http
POST /users
Content-Type: application/json

{
  "name": "Test User",
  "email": "test@example.com",
  "password": "Passw0rd"
}
```

Passwords need an uppercase letter, a lowercase letter, a digit, and at least 5 characters.

Log in:

```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "test@example.com",
  "password": "Passw0rd"
}
```

Response:

```json
{
  "accessToken": "eyJhbGciOi...",
  "refreshToken": "eyJhbGciOi...",
  "user": { "userId": 1, "name": "Test User", "email": "test@example.com" }
}
```

Create a product (admin):

```http
POST /products
Authorization: Bearer <accessToken>
Content-Type: application/json

{
  "title": "Wireless Mouse",
  "description": "Ergonomic 2.4GHz wireless mouse",
  "short_description": "Wireless mouse",
  "price": 799,
  "live": true,
  "outOfStock": false
}
```

## Configuration notes

- Access tokens expire after 10 minutes, refresh tokens after 1 hour (`security.jwt.*-expire-time`, in ms).
- Uploaded product images are stored on disk under `products/` (`app.files.upload.folder.products`).
- The `Order` entity maps to the `orders` table, because `ORDER` is a reserved word in MySQL.

## License

No license has been chosen yet.

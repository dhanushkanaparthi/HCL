# E-Commerce Backend (Spring Boot)

A Java 17 / Spring Boot REST API project covering FakeStore API integration and local Product CRUD operations.

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+ (or use the included H2 profile)
- Postman

## Run with MySQL
1. Start MySQL.
2. The application creates `ecommerce_db` if the MySQL user has permission.
3. Update credentials if needed:
   - `DB_URL`
   - `DB_USERNAME`
   - `DB_PASSWORD`
4. Run:
   ```bash
   mvn spring-boot:run
   ```
5. Base URL: `http://localhost:8080`

Default local MySQL settings are `root` / `root`. Change them to match your computer.

## Run without installing MySQL (H2)
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```
H2 console: `http://localhost:8080/h2-console`
JDBC URL: `jdbc:h2:mem:ecommerce_db`

## Local Product CRUD endpoints

| Method | Endpoint | Purpose | Success |
|---|---|---|---|
| POST | `/api/products` | Create product | 201 |
| GET | `/api/products` | Get products (paginated) | 200 |
| GET | `/api/products/{id}` | Get product by ID | 200 |
| PUT | `/api/products/{id}` | Update product | 200 |
| DELETE | `/api/products/{id}` | Delete product | 204 |

Pagination example:
`GET /api/products?page=0&size=5&sortBy=price&direction=desc`

### Example request body
```json
{
  "title": "Wireless Headphones",
  "price": 1499.00,
  "description": "Bluetooth headphones with a comfortable fit.",
  "category": "electronics",
  "image": "https://example.com/headphones.jpg"
}
```

## FakeStore API endpoints
These endpoints read from the external FakeStore API; they do not save data in your local database.

- `GET /api/fakestore/products`
- `GET /api/fakestore/products/{id}`

External API used: `https://fakestoreapi.com`

## Validation and error handling
- Product title is required and limited to 160 characters.
- Price is required, must be greater than zero, and supports up to 2 decimal places.
- Description, category and image URL have length limits.
- `GlobalExceptionHandler` returns a consistent JSON error response.
- Missing local product returns HTTP 404.

## Postman
Import `postman/Ecommerce-Backend.postman_collection.json` into Postman. Set the collection variable `baseUrl` to `http://localhost:8080`.

## Project structure
- `controller`: REST endpoints
- `service`: business logic
- `repository`: Spring Data JPA access
- `entity`: database entity
- `dto`: validated request model
- `client`: external FakeStore API client
- `exception`: custom exceptions and global error handler

## Notes
This project is a learning/assignment implementation. Test the endpoints locally before submitting. The GitHub repository link must be created from your own GitHub account after you push this project.

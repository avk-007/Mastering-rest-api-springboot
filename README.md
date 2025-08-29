# Mastering REST API with Spring Boot (Reference Project)

This project demonstrates **clean, secure, documented** REST APIs using Spring Boot 3:
- DTOs + Validation
- Global Exception Handling
- Pagination & Filtering
- JWT Auth (login/register + protected endpoints)
- Role-based authorization with `@PreAuthorize`
- OpenAPI/Swagger docs at `/swagger-ui/index.html`
- H2 in-memory DB with seed data

## Quickstart
```bash
mvn spring-boot:run
```

### Auth Flow
1. `POST /api/auth/register` with `{username,password,email}`
2. `POST /api/auth/login` with `{username,password}` → returns `access_token` (Bearer)
3. Use `Authorization: Bearer <token>` to call protected endpoints
4. `GET /api/auth/me` to fetch current profile

### Product APIs
- `GET /api/v1/products` — list all
- `GET /api/v1/products/{id}` — get by id
- `POST /api/v1/products` — create
- `PUT /api/v1/products/{id}` — update
- `DELETE /api/v1/products/{id}` — delete
- `GET /api/v2/products?page=0&size=10` — **paginated**

### Search examples (extend via repository):
- `findByCategory(String category, Pageable pageable)`
- `findByNameContainingIgnoreCase(String name, Pageable pageable)`

### Orders
- `POST /api/orders` with `{"productName":"iPhone 15","quantity":2}`
  - Deducts inventory transactionally, returns order confirmation

### Admin-only
- `DELETE /api/admin/users/{id}` requires role `ROLE_ADMIN`

## Notes
- Change `app.jwt.secret` in `application.yml` for production
- Replace H2 with MySQL/Postgres by changing datasource properties
- Add tests under `src/test/java` as needed


Inside the collection, click Add Request.

For Register → method = POST, URL = http://localhost:8080/api/auth/register.

Go to Body → raw → JSON and paste the register JSON.

Save the request in the collection.

Repeat step 3 for Login (POST /login) and Me (GET /me).

For /me, go to Authorization tab → choose Bearer Token → put your JWT token (you’ll update this every time you login).

Once done, you’ll have a collection with all 3 endpoints.

Right-click the collection → Export → save as .json file.

This file can be shared or imported back into Postman on any system.


//
Alright, let’s keep it dead simple with URLs + steps:

✅ Step 1 – Register a user

URL: http://localhost:8080/api/auth/register

Method: POST

Body (raw JSON):

{
"username": "john_doe",
"password": "Password@123",
"email": "john@example.com"
}

✅ Step 2 – Login to get JWT token

URL: http://localhost:8080/api/auth/login

Method: POST

Body (raw JSON):

{
"username": "john_doe",
"password": "Password@123"
}


Response will give you:

{
"access_token": "eyJhbGciOiJIUzI1NiIsInR5cCI6...",
"token_type": "Bearer"
}


👉 Copy the access_token.

✅ Step 3 – Get your own profile

URL: http://localhost:8080/api/auth/me

Method: GET

Headers:

Authorization: Bearer <paste_access_token_here>


Example:

Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6...


Expected Response:

{
"id": 1,
"username": "john_doe",
"email": "john@example.com",
"roles": ["USER"]
}


⚡ That’s it —

Register →

Login (get token) →

Call /me with token.

Do you want me to also give you the Postman test script that will automatically save the token from /login and use it in /me without copy-pasting?
# Product Orders API

A Spring Boot REST API for managing products and orders.

## Prerequisites

- Java 21

## Running the Application

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

### API Key Authentication

All API endpoints require an `X-API-Key` header. The default key is configured in
`src/main/resources/application.yaml` under `api.key`. This should be provided by an environment variable in non-development environments.

```bash
API_KEY=your-secret-key ./mvnw spring-boot:run
```

Example request:

```bash
curl -H "X-API-Key: changeme-secret-key" http://localhost:8080/v1/products
```

### API Documentation

Swagger UI is available without authentication at:

```
http://localhost:8080/swagger-ui/index.html
```

The raw OpenAPI spec is available at:

```
http://localhost:8080/v3/api-docs
http://localhost:8080/v3/api-docs.yaml
```

Use the **Authorize** button in Swagger UI to enter the API key before executing requests.

## Running the Tests

```bash
./mvnw test
```

## Generating the OpenAPI YAML

Running `verify` starts the application, generates `src/main/resources/static/ordermanagement-api.yaml`
from the live `/v3/api-docs.yaml` endpoint, then stops the application:

```bash
./mvnw verify
```

The generated file is written to `src/main/resources/static/ordermanagement-api.yaml` and is also
served at runtime via:

```
http://localhost:8080/ordermanagement-api.yaml
```

## Endpoints

### Products

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/v1/products` | Get all products |
| `GET` | `/v1/products/{id}` | Get a product by ID |
| `POST` | `/v1/products` | Create a new product |

### Orders

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/v1/orders` | Get all orders |
| `GET` | `/v1/orders/{id}` | Get an order by ID |
| `POST` | `/v1/orders` | Create a new order |

## Example Requests

### Create a Product

```bash
curl -X POST http://localhost:8080/v1/products \
  -H "X-API-Key: changeme-secret-key" \
  -H "Content-Type: application/json" \
  -d '{"name": "trousers", "price": 51.27}'
```

### Create an Order

```bash
curl -X POST http://localhost:8080/v1/orders \
  -H "X-API-Key: changeme-secret-key" \
  -H "Content-Type: application/json" \
  -d '{"orderNumber": "ORD-001", "products": [{"id": 1}, {"id": 2}]}'
```

## Assumptions and Transparency

### Domain

* Order and Product should have many additional fields including SKU, customerId and others these have been omitted.
* The api-key should not be in any sourcecode anywhere. It should always be provided by an environmental variable.
* It is assumed that lists returned and cache content will not become so large as to impact the functioning or performance of the application.

### Architectural Decisions

The most fundamental decision here is using java 21. This is a LTS release and allows the use of VirtualThreads. It goes a long way to providing scalability.

Caching is extremely simple, Product objects are very small so many thousand is still a small amount of memory. I have used caffeine as we can configure TTL, maxSize and other constraints if necessary.
Redis would be a good choice if the cache is shared between deployables. 
I have not included tests for caching but would in a production system. Product objects are entities so it would be unwise to cache them in production.

There is no transaction management.

### Transparency

I have used AI to provide a basis for this file and many tests. Always checking the output as AI is usually 'nearly right'.

Some code is included that I implemented elsewhere and I have used it here with minor amendments. I am considering this to be 'Library' code;
  * ValidationUtils
  * GlobalExceptionHandler
  * Domain
  * The various config classes.

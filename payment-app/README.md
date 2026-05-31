# Payment Manager

A full-stack payment method manager built with **Spring Boot**, **MySQL**, and plain **HTML/JS**.

## What it does
- Add payment methods (Credit Card, Debit Card, UPI)
- Store them in a MySQL database
- Trigger payments and log every transaction
- View full transaction history

## Tech stack
| Layer     | Technology            |
|-----------|-----------------------|
| Frontend  | HTML, CSS, JavaScript |
| Backend   | Java 17, Spring Boot 3 |
| Database  | MySQL 8               |
| ORM       | Spring Data JPA       |

## Project structure
```
payment-app/
├── pom.xml
└── src/main/
    ├── java/com/example/payment/
    │   ├── PaymentAppApplication.java   ← entry point
    │   ├── model/
    │   │   ├── PaymentMethod.java       ← database entity
    │   │   └── Transaction.java         ← database entity
    │   ├── repository/
    │   │   ├── PaymentMethodRepository.java
    │   │   └── TransactionRepository.java
    │   ├── service/
    │   │   └── PaymentService.java      ← business logic
    │   └── controller/
    │       └── PaymentController.java   ← REST API
    └── resources/
        ├── application.properties       ← DB config
        └── static/
            └── index.html               ← frontend
```

## Setup & run

### 1. Install prerequisites
- Java 17+ — https://adoptium.net
- Maven — https://maven.apache.org
- MySQL 8 — https://dev.mysql.com/downloads

### 2. Create the database
```sql
CREATE DATABASE payment_db;
```

### 3. Configure your credentials
Open `src/main/resources/application.properties` and set:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 4. Run the backend
```bash
./mvnw spring-boot:run
```
The app starts at **http://localhost:8080**

### 5. Open the frontend
Go to **http://localhost:8080** in your browser. The HTML file is served automatically.

## REST API

| Method | Endpoint                        | Description              |
|--------|---------------------------------|--------------------------|
| GET    | `/api/payments`                 | List all payment methods |
| POST   | `/api/payments`                 | Add a payment method     |
| DELETE | `/api/payments/{name}`          | Remove a payment method  |
| POST   | `/api/payments/{name}/pay`      | Make a payment           |
| GET    | `/api/transactions`             | View all transactions    |

### Example POST body
```json
{
  "name": "my-hdfc-card",
  "type": "CREDIT_CARD",
  "detail": "4111111111111111"
}
```
Types: `CREDIT_CARD`, `DEBIT_CARD`, `UPI`

## OOP design
This project uses the inheritance hierarchy from your original code:
- `PaymentMethod` (interface / entity) — defines the contract
- `Card` (abstract) — shared card fields
- `CreditCard`, `DebitCard` extend `Card`
- `Upi` implements `PaymentMethod` directly

The `PaymentService` uses the interface type, not the concrete class — this is **polymorphism** in action.

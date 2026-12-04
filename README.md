
# Food Delivery System

A backend REST API project developed using **Java** and **Spring Boot** to manage food delivery orders. The application provides endpoints to create, update, retrieve, and delete orders, with order data stored in **PostgreSQL** using Spring Data JPA.

## Technologies Used

- Java 21
- Spring Boot 4.1.1
- Spring Web MVC
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven

## Project Structure

```text
Food-Delivery-System/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── controller/
│   │   │   │   └── OrderController.java
│   │   │   ├── model/
│   │   │   │   ├── Cart.java
│   │   │   │   ├── Customer.java
│   │   │   │   ├── DeliveryPerson.java
│   │   │   │   ├── FoodItem.java
│   │   │   │   ├── Order.java
│   │   │   │   ├── OrderItem.java
│   │   │   │   ├── Restaurant.java
│   │   │   │   └── User.java
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── FoodDeliverySystemApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Current Features

- Create a food delivery order.
- Update an existing order.
- Retrieve an order using its ID.
- Delete an order using its ID.
- Store orders and order items using Spring Data JPA and PostgreSQL.
- Calculate an order total from item quantities and unit prices.
- Set a new order's initial status to `Pending`.

## REST API Endpoints

**Base URL:**

```text
http://localhost:8080/api/orders
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Create an order |
| PUT | `/api/orders` | Update an order |
| GET | `/api/orders/{id}` | Retrieve an order by ID |
| DELETE | `/api/orders/{id}` | Delete an order by ID |

## Setup and Run

### Prerequisites

- JDK 21
- PostgreSQL

### 1. Clone the Repository

```bash
git clone https://github.com/AsraFathima38/Food-Delivery-System.git
cd Food-Delivery-System
```

### 2. Create the Database

Create a PostgreSQL database named:

```sql
CREATE DATABASE food_delivery_db;
```

### 3. Configure Database Password

Set your PostgreSQL password using the `DB_PASSWORD` environment variable.

For Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_postgresql_password"
```

Replace the example with your actual local password. Never upload passwords to GitHub.

### 4. Run the Application

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on port `8080`.

## Testing the API

You can test the REST API endpoints using Postman.

Example endpoint:

```text
http://localhost:8080/api/orders
```

Use a JSON request body matching the fields accepted by the order API.

## Author

**Asra Fathima**

GitHub: [AsraFathima38](https://github.com/AsraFathima38)

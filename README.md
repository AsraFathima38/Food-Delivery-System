Food Delivery System

A backend REST API project developed using Java and Spring Boot to manage food delivery orders. The application provides endpoints to create, update, retrieve, and delete orders, with order data stored in PostgreSQL through Spring Data JPA.


Technologies Used


Java 21

Spring Boot 4.1.1

Spring Web MVC

Spring Data JPA

Hibernate

PostgreSQL

Maven


Project Structure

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
│   │   │   │   ├── IOrderRepository.java
│   │   │   │   └── OrderRepository.java
│   │   │   ├── service/
│   │   │   │   ├── IOrderService.java
│   │   │   │   └── OrderService.java
│   │   │   └── FoodDeliverySystemApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── mvnw
├── mvnw.cmd
└── pom.xml

Current Features


Create a food delivery order.

Update an existing order.

Retrieve an order using its ID.

Delete an order using its ID.

Store orders and their order items using Spring Data JPA and PostgreSQL.

Calculate an order total from its item quantities and unit prices.

Set a new order's initial status to Pending.


REST API Endpoints

The base URL is:


http://localhost:8080/api/orders

Method	Endpoint	Description
POST	/api/orders	Create an order
PUT	/api/orders	Update an order
GET	/api/orders/{id}	Retrieve an order by ID
DELETE	/api/orders/{id}	Delete an order by ID

Example request body

Use a JSON body similar to the following when creating an order:


{
  "customerId": 1,
  "deliveryAddress": "Mysuru, Karnataka",
  "items": [
    {
      "foodId": 101,
      "quantity": 2,
      "unitPrice": 120.0
    },
    {
      "foodId": 102,
      "quantity": 1,
      "unitPrice": 80.0
    }
  ]
}

Setup and Run

Prerequisites


JDK 21

PostgreSQL

Maven (or use the included Maven Wrapper)


1. Clone the repository

git clone https://github.com/AsraFathima38/Food-Delivery-System.git
cd Food-Delivery-System

2. Create the PostgreSQL database

Create a database named:


CREATE DATABASE food_delivery_db;

3. Configure the database password

The application reads the PostgreSQL password from the DB_PASSWORD environment variable. Set it to your local PostgreSQL password before starting the application.


Windows PowerShell:


$env:DB_PASSWORD="your_postgresql_password"

Replace the example value with your own local password. Do not commit database passwords or other secrets to GitHub.


4. Run the application

Windows:


.\mvnw.cmd spring-boot:run

macOS / Linux:


./mvnw spring-boot:run

The application is configured to use port 8080.


Testing the API

You can test the endpoints using Postman or another API client. For example, send a POST request to:


http://localhost:8080/api/orders

with the JSON request body shown above.


Notes


This repository currently contains the backend order-management API; it does not include a frontend user interface.

The current REST controller exposes order operations only.

Database settings are configured in src/main/resources/application.properties.

Hibernate is configured with ddl-auto=update in the current project configuration.


Author

Asra Fathima


GitHub: AsraFathima38


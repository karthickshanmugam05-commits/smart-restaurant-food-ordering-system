# Smart Restaurant Food Ordering System

## Project Overview
A web-based restaurant food ordering system developed using Java Spring Boot and MySQL. Customers can view the food menu, add items to their cart, and place orders. Restaurant administrators can manage customer orders and update order statuses.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- HTML
- CSS
- JavaScript
- Maven

## Features

### Customer Module
- View available food items
- Add food items to cart
- Enter table number
- Place food orders
- View order confirmation

### Admin Module
- View all customer orders
- View food and order details
- Update order status
- Manage order progress

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/foods | View food menu |
| POST | /api/foods | Add food |
| DELETE | /api/foods/{id} | Delete food |
| GET | /api/orders | View orders |
| POST | /api/orders | Place order |
| PATCH | /api/orders/{id}/status | Update order status |

## How to Run

1. Install Java and MySQL.
2. Create a MySQL database named `restaurant_db`.
3. Configure the database username and password.
4. Set the `DB_PASSWORD` environment variable.
5. Run the application:

```bash
./mvnw spring-boot:run
```

For Windows PowerShell:

```powershell
.\mvnw spring-boot:run
```

6. Open the customer page:

`http://localhost:8081/index.html`

7. Open the admin dashboard:

`http://localhost:8081/admin.html`

## Project Status
Core customer ordering and admin order-management features implemented.
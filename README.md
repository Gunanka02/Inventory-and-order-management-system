# Inventory & Order Management System

A full-stack web application for managing inventory, orders, and suppliers with role-based authentication.

## Features

### Authentication & Roles
- Admin and Staff login/registration
- JWT-based authentication
- Role-based access control

### Product Management
- Add, edit, delete products
- SKU management
- Category organization
- Supplier association

### Inventory Tracking
- Real-time stock levels
- Low stock alerts
- Automatic stock updates on orders

### Order Management
- View and process orders
- Order status tracking (Pending, Processing, Shipped, Delivered, Cancelled)
- Order history and reporting

### Supplier Management
- Add and manage suppliers
- Contact information tracking
- Supplier-product relationships

### Dashboard & Reports
- Key metrics overview
- Low stock alerts
- Order statistics
- Sales reporting

## Technology Stack

### Backend
- **Java Spring Boot 3.2.0**
- **Spring Security** (JWT Authentication)
- **Spring Data JPA** (Database ORM)
- **MySQL** (Database)
- **Maven** (Build Tool)

### Frontend
- **React 18**
- **Material-UI** (UI Components)
- **React Router** (Navigation)
- **Axios** (HTTP Client)

## Setup Instructions

### Prerequisites
- Java 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

### Database Setup
1. Install MySQL and create a database:
```sql
CREATE DATABASE inventory_db;
```

2. Update database credentials in `backend/src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    username: your_username
    password: your_password
```

### Backend Setup
1. Navigate to backend directory:
```bash
cd backend
```

2. Install dependencies and run:
```bash
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Frontend Setup
1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:3000`

## Default Users

After starting the application, you can register users with the following roles:
- **ADMIN**: Full access to all features
- **STAFF**: Limited access (view-only for most features)

## API Endpoints

### Authentication
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration

### Products
- `GET /api/products` - Get all products
- `POST /api/products` - Create product (Admin only)
- `PUT /api/products/{id}` - Update product (Admin only)
- `DELETE /api/products/{id}` - Delete product (Admin only)
- `GET /api/products/low-stock` - Get low stock products

### Orders
- `GET /api/orders` - Get all orders
- `POST /api/orders` - Create order
- `PUT /api/orders/{id}/status` - Update order status

### Suppliers
- `GET /api/suppliers` - Get all suppliers
- `POST /api/suppliers` - Create supplier (Admin only)
- `PUT /api/suppliers/{id}` - Update supplier (Admin only)
- `DELETE /api/suppliers/{id}` - Delete supplier (Admin only)

## Project Structure

```
├── backend/
│   ├── src/main/java/com/inventory/
│   │   ├── controller/          # REST Controllers
│   │   ├── service/             # Business Logic
│   │   ├── repository/          # Data Access Layer
│   │   ├── model/               # Entity Models
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── security/            # Security Configuration
│   │   └── config/              # Application Configuration
│   └── src/main/resources/
│       └── application.yml      # Application Properties
├── frontend/
│   ├── src/
│   │   ├── components/          # Reusable Components
│   │   ├── pages/               # Page Components
│   │   ├── services/            # API Services
│   │   └── utils/               # Utility Functions
│   └── public/
└── README.md
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.
# SneakerX - Premium Sneaker Marketplace

A Spring Boot e-commerce application for selling premium sneakers, inspired by StockX. Built with JPA, PostgreSQL, and featuring a modern, responsive web interface.

## Features

- ✅ Spring Boot 3.5.4 with Java 21
- ✅ Spring Data JPA for database operations
- ✅ PostgreSQL database integration
- ✅ Thymeleaf templating engine
- ✅ Responsive and modern UI design
- ✅ 10 premium sneaker listings with detailed information
- ✅ Advanced search functionality
- ✅ Shopping cart with session management
- ✅ Size selection and quantity controls
- ✅ Mobile-responsive design
- ✅ Lombok for clean, concise code

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12 or higher

## Database Setup

### 1. Install PostgreSQL

Download and install PostgreSQL from [https://www.postgresql.org/download/](https://www.postgresql.org/download/)

### 2. Create Database

```sql
-- Connect to PostgreSQL as superuser
psql -U postgres

-- Create database
CREATE DATABASE demo1_db;

-- Verify database creation
\l
```

### 3. Update Database Credentials

Edit `src/main/resources/application.properties` and update the database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/demo1_db
spring.datasource.username=postgres
spring.datasource.password=1998
```

## Running the Application

### 1. Build the Project

```bash
mvn clean install
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

Or using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

### 3. Access the Application

Open your browser and navigate to: `http://localhost:8080`

## Sample Sneakers

The application automatically creates 10 premium sneakers:

### Nike Collection
- **Air Jordan 1 Retro High OG** - $299.99 (Chicago colorway)
- **Air Force 1 '07** - $129.99 (Classic white)
- **Air Max 270** - $159.99 (White/Blue)
- **Air Jordan 4 Retro** - $249.99 (Fire Red)

### Adidas Collection
- **Yeezy Boost 350 V2** - $399.99 (Zebra)
- **Ultra Boost 22** - $189.99 (Black/White)
- **Stan Smith** - $89.99 (White/Green)
- **Gazelle** - $79.99 (Blue/White)

### Other Brands
- **Chuck Taylor All Star** - $69.99 (Converse)
- **Old Skool** - $64.99 (Vans)

## Features Overview

### 🏠 Home Page
- Hero section with call-to-action
- Grid display of all sneakers
- Brand filtering (Nike, Adidas, Converse, Vans)
- Quick add to cart functionality
- Responsive design

### 🔍 Search Functionality
- Search by sneaker name, brand, description, or colorway
- Real-time filtering
- Case-insensitive search

### 👟 Sneaker Detail Page
- High-quality product images
- Detailed product information
- Size selection (US 7-12)
- Quantity controls
- Add to cart with size and quantity
- Stock information

### 🛒 Shopping Cart
- Session-based cart management
- Quantity adjustment
- Remove items
- Order summary with tax calculation
- Checkout button (placeholder)

## Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── controller/
│   │   │   └── HomeController.java
│   │   ├── model/
│   │   │   ├── Sneaker.java
│   │   │   └── CartItem.java
│   │   ├── repository/
│   │   │   ├── SneakerRepository.java
│   │   │   └── CartItemRepository.java
│   │   ├── service/
│   │   │   ├── SneakerService.java
│   │   │   └── CartService.java
│   │   └── Demo1Application.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           ├── home.html
│           ├── sneaker-detail.html
│           └── cart.html
```

## Technologies Used

- **Spring Boot**: Main framework
- **Spring Data JPA**: Database abstraction layer
- **PostgreSQL**: Database
- **Thymeleaf**: Template engine
- **Lombok**: Reduces boilerplate code
- **Maven**: Build tool
- **HTML5/CSS3**: Frontend styling
- **JavaScript**: Interactive functionality

## Lombok Features Used

The project uses Lombok to reduce boilerplate code:

- **@Data**: Generates getters, setters, toString, equals, and hashCode
- **@NoArgsConstructor**: Generates no-args constructor
- **@AllArgsConstructor**: Generates constructor with all fields
- **@Builder**: Implements the Builder pattern
- **@RequiredArgsConstructor**: Generates constructor for final fields (dependency injection)

### Example of Lombok Usage

```java
@Entity
@Table(name = "sneakers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sneaker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String name;
    
    // ... other fields
}

// Usage with Builder pattern
Sneaker sneaker = Sneaker.builder()
    .name("Air Jordan 1")
    .brand("Nike")
    .price(new BigDecimal("299.99"))
    .colorway("White/Red/Black")
    .build();
```

## API Endpoints

- `GET /` - Home page with all sneakers
- `GET /search?q={searchTerm}` - Search sneakers
- `GET /sneaker/{id}` - Sneaker detail page
- `GET /cart` - Shopping cart page
- `POST /cart/add` - Add item to cart
- `POST /cart/remove` - Remove item from cart
- `POST /cart/update` - Update item quantity

## Configuration

The application uses the following key configurations:

- **Database**: PostgreSQL with JPA/Hibernate
- **Port**: 8080
- **Template Engine**: Thymeleaf
- **Auto DDL**: Update (tables created automatically)
- **Session Management**: HTTP Session-based cart

## Troubleshooting

### Database Connection Issues

1. Ensure PostgreSQL is running
2. Verify database credentials in `application.properties`
3. Check if the database `demo1_db` exists
4. Ensure the user has proper permissions

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:

```properties
server.port=8081
```

### Lombok Issues

If you encounter Lombok-related issues:

1. Ensure your IDE has Lombok plugin installed
2. Enable annotation processing in your IDE
3. Clean and rebuild the project: `mvn clean install`

## Future Enhancements

- User authentication and accounts
- Payment processing integration
- Order history and tracking
- Wishlist functionality
- Product reviews and ratings
- Admin panel for inventory management
- Email notifications
- Advanced filtering (price range, release year, etc.)

## License

This project is for demonstration purposes.
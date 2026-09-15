# 🚗 UberBackendChief

A backend clone of Uber built with Java and Spring Boot. This project demonstrates building scalable, production-ready APIs for ride-sharing applications.

## 📋 Overview

UberBackendChief is a comprehensive backend implementation showcasing:
- RESTful API design
- Database design for ride-sharing systems
- Authentication and authorization
- Real-time location tracking
- Payment processing simulation
- User and driver management

## 🛠️ Tech Stack

- **Language**: Java
- **Framework**: Spring Boot
- **Database**: MySQL/PostgreSQL
- **Build Tool**: Maven
- **API**: REST API
- **Version Control**: Git

## ✨ Features

- User registration and authentication
- Driver management and verification
- Ride booking and cancellation
- Real-time location tracking
- Rating and review system
- Payment processing
- Admin dashboard APIs
- Comprehensive error handling

## 📦 Project Structure

```
UberBackendChief/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/uber/
│   │   │       ├── controller/    # REST Controllers
│   │   │       ├── service/       # Business logic
│   │   │       ├── repository/    # Data access
│   │   │       ├── model/         # Entity classes
│   │   │       └── util/          # Utilities
│   │   └── resources/
│   │       └── application.yml    # Configuration
│   └── test/                      # Unit tests
├── pom.xml                        # Maven dependencies
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- MySQL 8.0+ (or PostgreSQL)

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/shorajgoat/UberBackendChief.git
cd UberBackendChief
```

2. **Configure Database**
   - Create a new database
   - Update `src/main/resources/application.yml` with your database credentials

3. **Build the project**
```bash
mvn clean install
```

4. **Run the application**
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### User Management
- `POST /api/users/register` - Register new user
- `POST /api/users/login` - User login
- `GET /api/users/{id}` - Get user details
- `PUT /api/users/{id}` - Update user profile

### Driver Management
- `POST /api/drivers/register` - Register driver
- `GET /api/drivers/{id}` - Get driver details
- `PUT /api/drivers/{id}/status` - Update driver status

### Rides
- `POST /api/rides/book` - Book a ride
- `GET /api/rides/{id}` - Get ride details
- `PUT /api/rides/{id}/cancel` - Cancel a ride
- `PUT /api/rides/{id}/complete` - Complete a ride

### Ratings & Reviews
- `POST /api/ratings` - Submit rating
- `GET /api/ratings/ride/{rideId}` - Get ride ratings

## 🗄️ Database Schema

Key entities:
- **User**: Passenger details
- **Driver**: Driver information
- **Vehicle**: Vehicle details
- **Ride**: Ride bookings
- **Location**: Location tracking
- **Payment**: Payment records
- **Rating**: User and driver ratings

## 🧪 Testing

Run unit tests:
```bash
mvn test
```

## 🔐 Security Features

- JWT authentication
- Password encryption
- Role-based access control
- Input validation
- SQL injection prevention

## 📝 Configuration

Update `application.yml` for:
- Database connection
- Server port
- JWT secret key
- Email settings
- Payment gateway integration

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💼 Author

**Shoraj Goat**
- GitHub: [@shorajgoat](https://github.com/shorajgoat)

## 🙏 Acknowledgments

- Spring Boot documentation
- Uber's architecture patterns
- Open-source community

---

Made with ❤️ by [@shorajgoat](https://github.com/shorajgoat)

# Real-Time Stock Alert System

A Spring Boot application that monitors stock prices and instantly notifies users via WebSocket when a stock hits their target price. Supports both real and mock stock data sources, making it easy to develop and test without an API key.

---

## Features

- **User Registration & Login** — secure user management with Spring Security
- **Stock Alert Subscriptions** — users can subscribe to price alerts for any stock
- **Real-Time WebSocket Notifications** — instant push alerts when a target price is reached
- **REST API** — full set of endpoints to manage users and alert subscriptions
- **Switchable Stock Data Source** — toggle between real market data and mock/simulated prices
- **Docker Support** — containerised and ready to deploy

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot |
| Real-Time | WebSocket (STOMP) |
| Security | Spring Security |
| Database | H2 (in-memory) |
| Build Tool | Maven |
| Containerisation | Docker |

---

## Project Structure

```
src/main/java/com/justin/project/
├── config/
│   ├── SecurityConfig.java               # Spring Security configuration
│   └── WebSocketConfig.java              # WebSocket broker configuration
├── controller/
│   ├── AlertSubscriptionController.java  # Alert subscription endpoints
│   ├── AlertWebSocketController.java     # WebSocket message handling
│   ├── TestAlertController.java          # Test/trigger endpoints
│   └── UserController.java              # User registration & management
├── dto/
│   └── PriceAlert.java                  # Alert data transfer object
├── model/
│   ├── AlertSubscription.java           # Alert subscription entity
│   └── User.java                        # User entity
├── repository/
│   ├── AlertSubscriptionRepository.java
│   └── UserRepository.java
├── runner/
│   └── UserTestRunner.java              # Seed data on startup
├── service/
│   ├── MockStockPriceService.java       # Simulated stock prices
│   ├── RealStockPriceService.java       # Live market data
│   ├── StockPriceService.java           # Service interface
│   ├── PriceAlertNotifier.java          # Sends WebSocket alerts
│   ├── PriceCheckerScheduler.java       # Scheduled price checks
│   └── UserService.java                 # User business logic
└── StockAlertProjectApplication.java
```

---

## Getting Started

### Prerequisites
- Java 17+
- Maven
- Docker (optional)

### Run Locally

```bash
# Clone the repository
git clone https://github.com/justinthomas11/Real-Time-Stock-Alert-System.git
cd Real-Time-Stock-Alert-System

# Run with Maven
./mvnw spring-boot:run
```

The app will start at `http://localhost:8080`

### Run with Docker

```bash
docker build -t stock-alert-system .
docker run -p 8080:8080 stock-alert-system
```

---

## Switching Stock Data Source

The app supports both real and mock stock price services. To switch, update `application.properties`:

```properties
# Use mock data (default for development)
stock.service=mock

# Use real market data
stock.service=real
```

---

## API Endpoints

### Users
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/users/register` | Register a new user |
| `GET` | `/api/users/{id}` | Get user by ID |

### Alert Subscriptions
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/alerts/subscribe` | Subscribe to a stock price alert |
| `GET` | `/api/alerts/{userId}` | Get all alerts for a user |
| `DELETE` | `/api/alerts/{id}` | Remove an alert subscription |

### WebSocket
| Destination | Description |
|---|---|
| `/topic/alerts/{userId}` | Receive real-time price alerts |

---

## Database

The app uses **H2 in-memory database** for simplicity. The H2 console is accessible at:

```
http://localhost:8080/h2-console
```

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:testdb` |
| Username | `sa` |
| Password | _(leave blank)_ |

---

## License

This project was developed for learning and portfolio purposes.

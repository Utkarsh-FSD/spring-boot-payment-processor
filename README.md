# spring-boot-payment-processor
A Spring Boot console application (springboot03) demonstrating interface-based Dependency Injection using Constructor Injection, @Service, @Primary, and @Qualifier through an Order &amp; Payment processing scenario (UPI and Card payments).
# Spring Boot Payment Processor (`springboot03`)

A clean, beginner-friendly **Spring Boot** console application demonstrating interface-based Dependency Injection using **Constructor Injection**, **`@Service`**, **`@Primary`**, **`@Qualifier`**, and externalized configuration with **`@Value`**.

The application models an order checkout flow supporting multiple payment implementations (`UPI` as the default via `@Primary` and `Card` explicitly selected via `@Qualifier`).

## 🛠️ Tech Stack
- **Java:** 17
- **Spring Boot:** 3.3.5
- **Build Tool:** Maven
- **Dependencies:** `spring-boot-starter`, `spring-boot-starter-test` 

## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/spring-boot-payment-processor.git](https://github.com/Utkarsh-FSD/spring-boot-payment-processor.git)

## 📂 Project Structure
```text
springboot03/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   ├── com/
        │   │   └── OrderApplication.java            # Main Spring Boot entry point
        │   ├── com/processor/
        │   │   └── OrderProcessor.java              # Uses constructor injection (@Primary & @Qualifier)
        │   └── com/service/
        │       ├── PaymentService.java              # Payment strategy interface
        │       ├── UpiPaymentService.java           # @Service("upiPayment") & @Primary
        │       └── CardPaymentService.java          # @Service("cardPayment")
        └── resources/
            └── application.properties               # Externalized store name & currency

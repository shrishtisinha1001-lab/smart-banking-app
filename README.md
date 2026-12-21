# Smart Banking Application

A console-based banking application built with Java, Spring Core, and Maven. It demonstrates constructor-based dependency injection, Spring component scanning, and a clean separation between the console UI, banking service, repository, model, and notification layers.

## Features

- Create a bank account
- Deposit money
- Withdraw money
- Check an account balance
- View all accounts
- Prevent duplicate account numbers and email addresses
- Send console notifications after successful account operations

Account data is stored in memory and is reset whenever the application stops.

## Tech Stack

- Java 21
- Spring Framework 6 / Spring Boot 3.5.9 dependencies
- Maven
- BigDecimal for monetary values

## Prerequisites

Make sure the following tools are installed:

- [JDK 21](https://www.oracle.com/java/technologies/downloads/)
- [Apache Maven](https://maven.apache.org/download.cgi)

Verify the installations:

```bash
java -version
mvn -version
```

## Getting Started

Clone the repository and enter the project directory:

```bash
git clone https://github.com/shrishtisinha1001-lab/smart-banking-app.git
cd smart-banking-app
```

Build the application:

```bash
mvn clean package
```

Run it with Maven:

```bash
mvn spring-boot:run
```

Alternatively, run `com.springproject.Main` from an IDE such as IntelliJ IDEA or Eclipse.

## Using the Application

The application displays a menu in the terminal:

```text
1. Create Account
2. Deposit Money
3. Withdraw Money
4. Check Balance
5. View All Accounts
6. Exit
```

Example workflow:

1. Choose `1` to create an account.
2. Enter an account number, holder name, email, and initial balance.
3. Choose `2` to deposit or `3` to withdraw money.
4. Choose `4` to view a balance or `5` to list all accounts.
5. Choose `6` to exit.

## Project Structure

```text
src/main/java/com/springproject/
├── Main.java                  # Application entry point
├── config/
│   └── AppConfig.java         # Spring component scanning configuration
├── model/
│   └── BankAccount.java       # Bank account model and validation
├── repository/
│   ├── AccountRepository.java
│   ├── InMemoryAccountRepository.java
│   └── FileMemory.java
├── service/
│   └── BankService.java       # Banking business operations
├── notification/
│   ├── NotificationService.java
│   └── ConsoleNotificationService.java
└── ui/
    └── BankingConsole.java    # Interactive terminal menu

src/main/resources/config/
└── app.xml                    # Optional XML bean configuration example
```

The application currently uses `InMemoryAccountRepository` and is configured through `AppConfig` by Spring component scanning. The XML configuration in `src/main/resources/config/app.xml` is not loaded by `Main`.

## Architecture

Spring injects the following dependencies using constructors:

- `BankingConsole` depends on `BankService`
- `BankService` depends on `AccountRepository` and `NotificationService`
- `InMemoryAccountRepository` stores accounts in a `HashMap`
- `ConsoleNotificationService` prints operation notifications

## Input and Validation

- Initial balances cannot be negative.
- Deposit and withdrawal amounts must be positive.
- Account numbers and email addresses must be unique.
- Unknown account numbers return an account-not-found error.

## Build and Run

Compile the project:

```bash
mvn compile
```

Run the test/build lifecycle:

```bash
mvn test
```

Package the application:

```bash
mvn clean package
```

# SneakerLab 👟

## Overview

SneakerLab is a Java console-based sneaker ordering application developed as part of the Object-Oriented Programming coursework at Westminster International University in Tashkent.

The application simulates a sneaker shopping experience, allowing customers to browse different sneaker types, configure product options, apply customisations, manage their orders and complete checkout using simulated payment methods.

The project demonstrates core Object-Oriented Programming (OOP) principles and three design patterns: Factory Method, Decorator and Command.

## Features

### 1. Sneaker Catalogue

Customers can choose from three types of sneakers:

| Sneaker Type | Brand and Model | Base Price |
|---|---|---:|
| Running | Nike Pegasus | $120 |
| Basketball | Nike LeBron 21 | $180 |
| Lifestyle | Adidas Samba OG | $110 |

Customers can also specify the sneaker size, colour and product-specific options.

### 2. Order Management

- Create a new order.
- Add multiple sneakers to a single order.
- View individual sneakers and their prices.
- Calculate the total order price.
- Track the order status.
- Cancel an order before successful checkout.

### 3. Sneaker Customisation

Customers can add optional features to their sneakers:

| Customisation | Additional Cost |
|---|---:|
| Premium Laces | $10 |
| Cushioned Insoles | $15 |
| Waterproof Coating | $20 |

Customisations dynamically update the sneaker's description and price. Multiple customisations can be combined on the same sneaker.

### 4. Undo Functionality

Customers can undo their most recent customisation.

Each sneaker has its own customisation history, allowing customers to undo changes independently without affecting other sneakers in the order.

### 5. Payment Processing

The application supports two simulated payment methods:

- Card Payment
- Cash Payment

An order is confirmed only when payment is successful. If payment fails, the order remains pending, allowing the customer to try another payment method or cancel the order.

### 6. Input Validation

The console interface validates user input, including menu selections and required text fields. Invalid choices are handled with appropriate messages, allowing customers to correct their input without unexpectedly terminating the application.

## Object-Oriented Programming Concepts

The project applies the following OOP principles:

### Encapsulation

Classes encapsulate their internal data using private fields and provide appropriate constructors, getters and setters to control access to their attributes.

For example, the `Sneaker` class validates product information and provides methods to access and update relevant properties.

### Inheritance

The abstract `Sneaker` class acts as a common parent for three concrete sneaker types:

- `RunningSneaker`
- `BasketballSneaker`
- `LifestyleSneaker`

Each subclass inherits shared sneaker attributes and implements its own sneaker-specific behaviour.

### Abstraction

Abstract classes and interfaces define common contracts while hiding implementation details.

Examples include:

- `Sneaker` – abstract base class for sneaker types.
- `SneakerComponent` – defines common sneaker component operations.
- `SneakerFactory` – defines the sneaker creation contract.
- `SneakerCommand` – defines command execution and undo operations.
- `IPaymentMethod` – defines the payment behaviour.

### Polymorphism

Polymorphism allows the application to work with different implementations through shared parent types and interfaces.

For example, different sneaker factories create different sneaker subclasses, while card and cash payment classes implement the same payment interface.

The `SneakerComponent` interface also allows the application to work with original sneakers and decorated sneakers through the same type.

## Design Patterns

Three design patterns are implemented in the project.

### 1. Factory Method – Creational Pattern

The Factory Method pattern is used to create different sneaker types without placing the object creation logic directly in the user interface.

**Main classes:**
- `SneakerFactory`
- `RunningSneakerFactory`
- `BasketballSneakerFactory`
- `LifestyleSneakerFactory`

Each concrete factory is responsible for creating its corresponding sneaker type.

### 2. Decorator – Structural Pattern

The Decorator pattern allows additional features to be added to sneakers dynamically without modifying the original sneaker classes.

**Main classes:**
- `SneakerComponent`
- `SneakerDecorator`
- `PremiumLaces`
- `CushionedInsole`
- `WaterproofCoating`

Each decorator wraps an existing sneaker component, adds its own additional cost and extends the sneaker description. Multiple decorators can be combined to create customised sneakers.

### 3. Command – Behavioural Pattern

The Command pattern encapsulates customisation operations into separate command objects, making it possible to execute and undo them.

**Main classes:**
- `SneakerCommand`
- `AddCustomizationCommand`
- `UndoManager`

The `UndoManager` maintains a history of successfully executed commands and uses a last-in, first-out (LIFO) approach to undo the most recent customisation.

## Project Structure

The project is organised into packages according to their responsibilities.

```text
src/main/java/com/sneakerlab/
│
├── Main.java
│
├── command/
│   ├── AddCustomizationCommand.java
│   ├── SneakerCommand.java
│   └── UndoManager.java
│
├── customization/
│   ├── CushionedInsole.java
│   ├── CustomizationSession.java
│   ├── PremiumLaces.java
│   ├── SneakerDecorator.java
│   └── WaterproofCoating.java
│
├── factory/
│   ├── BasketballSneakerFactory.java
│   ├── LifestyleSneakerFactory.java
│   ├── RunningSneakerFactory.java
│   └── SneakerFactory.java
│
├── model/
│   ├── AnkleSupport.java
│   ├── BasketballSneaker.java
│   ├── CourtSurface.java
│   ├── CushioningLevel.java
│   ├── LifestyleCategory.java
│   ├── LifestyleSneaker.java
│   ├── Order.java
│   ├── OrderStatus.java
│   ├── RunningSneaker.java
│   ├── RunningSurface.java
│   ├── Sneaker.java
│   ├── SneakerComponent.java
│   ├── TractionLevel.java
│   └── UsageOccasion.java
│
├── payment/
│   ├── CardPayment.java
│   ├── CashPayment.java
│   └── IPaymentMethod.java
│
├── service/
│   └── OrderService.java
│
└── ui/
    └── ConsoleUI.java
```

### Package Responsibilities

| Package | Responsibility |
|---|---|
| `command` | Implements customisation commands and undo functionality. |
| `customization` | Contains decorators and customisation session management. |
| `factory` | Creates different types of sneakers. |
| `model` | Contains sneaker, order and related domain classes and enums. |
| `payment` | Implements the available payment methods. |
| `service` | Handles order-related business operations. |
| `ui` | Provides the interactive console interface. |

## Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Version Control:** Git and GitHub

The project uses Java's standard library and does not require additional external dependencies.

## How to Run the Application

The `main` branch contains the integrated version of the application and should be used to run the project.

1. Clone the project repository or download its source code.
2. If working with Git, switch to the `main` branch.
3. Open the project in IntelliJ IDEA.
4. Configure a compatible Java Development Kit (JDK).
5. Navigate to `src/main/java/com/sneakerlab/Main.java`.
6. Run the `main()` method.

The SneakerLab console interface will start.

## Git Branching and Collaboration

Git and GitHub were used for version control and collaborative development.

Development tasks were organised across separate branches to allow features to be implemented independently. Completed changes were integrated into the `main` branch through pull requests.

The `main` branch contains the combined application and is the recommended branch for running and reviewing the project.

## Application Workflow

1. Start the application.
2. Select a sneaker from the available catalogue.
3. Configure its size, colour and product-specific options.
4. Add additional sneakers to the order if required.
5. Apply customisations to individual sneakers.
6. Undo customisations when necessary.
7. Review the order and total price.
8. Select a payment method.
9. Complete checkout or cancel the order.

## Limitations

- The sneaker catalogue contains predefined products.
- Payment processing is simulated and does not connect to real banking services.
- Orders are managed during the current application session and are not saved to a database.
- The application uses a console-based interface rather than a graphical user interface.

## Authors

Developed as a collaborative Object-Oriented Programming coursework project at Westminster International University in Tashkent.
Students: 00023970, 00021396
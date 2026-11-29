# Factory Design Pattern

**Category:** Creational Design Pattern

## 1. Definition
Factory Pattern provides a separate mechanism for creating objects without exposing the object creation logic to the client.

**In simple terms:** Instead of creating objects directly, we delegate object creation to a Factory.

**Main idea:** Separate object creation from object usage.

## 2. Problem It Solves
- Avoids scattered object creation logic.
- Reduces tight coupling with concrete classes.
- Centralizes object creation.
- Makes adding new object types easier.

## 3. Real-World Example: Notification System

An application supports:
- Email notifications
- SMS notifications
- WhatsApp notifications
- Push notifications

**Without Factory:**
- Different services create notification objects independently.
- Object creation logic is scattered.
- Adding new notification types may require modifying multiple classes.

**With Factory:**
- A common Notification interface is created.
- Each notification type has its own implementation.
- A NotificationFactory handles object creation.
- Client requests an object without knowing its creation details.

## 4. Main Components

1. **Product Interface:** Defines common behaviour for all objects.
2. **Concrete Products:** Actual implementations of the interface.
3. **Factory:** Handles object creation logic.
4. **Client:** Requests objects from the Factory.

## 5. How It Works

1. Client requests a particular object.
2. Factory receives the request.
3. Factory decides which concrete object to create.
4. Factory creates and returns the object.
5. Client uses the returned object without knowing its creation details.

## 6. When to Use Factory Pattern

Look for these clues:
- Object creation logic is complex.
- Multiple types of objects share a common interface.
- Object type needs to be decided at runtime.
- Object creation logic is repeated across multiple classes.
- You want to separate object creation from business logic.

**Examples:**
- Notification system: Email, SMS, WhatsApp.
- Payment system: UPI, Card, PayPal.
- Vehicle booking: Car, Bike, Truck.
- Document processing: PDF, Excel, Word.
- Database connections: MySQL, PostgreSQL.

## 7. When NOT to Use

- Object creation is simple and straightforward.
- Only one implementation exists with no expected variation.
- A separate Factory adds unnecessary complexity.

## 8. Advantages

- Separates object creation from object usage.
- Reduces dependency on concrete classes.
- Centralizes object creation logic.
- Improves maintainability and testability.
- Makes adding new product types easier.

## 9. Factory vs Strategy

| Factory | Strategy |
|---|---|
| Creational pattern | Behavioral pattern |
| Focuses on object creation | Focuses on interchangeable behaviour |
| Decides which object to create | Decides which algorithm to execute |
| Hides creation logic | Encapsulates algorithm logic |
| Example: Create UPI or Card payment object | Example: Execute different payment algorithms |

**Easy way to remember:**
- Factory = Which object should I create?
- Strategy = Which behaviour should I use?

## 10. Interview Revision

**Definition:** Provides a mechanism to create objects without exposing their creation logic to the client.

**Category:** Creational.

**Main components:**
1. Product Interface
2. Concrete Products
3. Factory
4. Client

**Recognition clue:** Object creation logic is complex or varies depending on the requirement.

**Key principle:** Separate object creation from object usage.

**Common example:** Notification Factory creating Email, SMS or WhatsApp notification objects.

**One-line interview answer:**

Factory Pattern encapsulates object creation logic in a separate Factory, allowing clients to request objects without depending directly on their concrete implementations.
# Strategy Design Pattern

**Category:** Behavioral Design Pattern

## 1. Definition
Strategy Pattern defines a family of algorithms, encapsulates each one into a separate class, and makes them interchangeable at runtime.

**In simple terms:** Multiple ways of performing the same task are implemented separately, allowing us to switch between them without modifying the class that uses them.

## 2. Problem It Solves
- Avoids large if-else or switch statements.
- Reduces tight coupling between classes.
- Makes adding new behaviours easier.
- Allows algorithms to be changed independently.

## 3. Real-World Example: Payment System

An e-commerce application supports multiple payment methods:
- UPI
- Credit Card
- PayPal

**Without Strategy Pattern:**
- PaymentService contains all payment logic.
- Uses if-else to select payment methods.
- Adding a new payment method requires modifying PaymentService.
- The class becomes difficult to maintain.

**With Strategy Pattern:**
- Create a common PaymentStrategy interface.
- Implement separate classes for each payment method.
- PaymentService uses the common interface instead of concrete implementations.
- Payment methods can be switched without changing PaymentService.

## 4. Main Components

1. **Strategy Interface:** Defines a common contract for all algorithms.
2. **Concrete Strategies:** Implement different versions of the algorithm.
3. **Context:** Maintains a reference to the Strategy interface and delegates execution to it.

## 5. How It Works

1. Client selects a particular strategy.
2. Context receives and maintains that strategy.
3. Context delegates the task to the selected strategy.
4. The selected strategy executes its own implementation.
5. Another strategy can be selected whenever required.

## 6. When to Use Strategy Pattern

Look for these clues in LLD problems:

- Multiple ways of performing the same operation.
- Different algorithms need to be interchangeable.
- Too many if-else/switch conditions for selecting behaviour.
- New behaviours should be added without modifying the Context class.

**Examples:**
- Payment methods: UPI, Card, PayPal.
- Navigation: Driving, Walking, Cycling.
- Pricing: Normal, Surge, Premium.
- Sorting: Quick Sort, Merge Sort.
- Delivery: Standard, Express.

## 7. When NOT to Use

- Simple if-else conditions.
- When there is only one algorithm and no expected variation.
- When introducing multiple classes adds unnecessary complexity.

## 8. Advantages

- Follows Open/Closed Principle (OCP).
- Follows composition over inheritance.
- Improves maintainability and testability.
- Makes algorithms interchangeable.
- Reduces conditional logic in the Context.

## 9. Strategy vs State Pattern

| Strategy | State |
|---|---|
| Changes the algorithm used | Changes behaviour based on current state |
| Selected by client/configuration | Usually changes through state transitions |
| Example: Payment methods | Example: Order lifecycle |
| Which way should I perform a task? | What state am I currently in? |

## 10. Interview Revision

**Definition:** Encapsulates a family of algorithms into separate classes and makes them interchangeable.

**Category:** Behavioral.

**Three components:**
1. Strategy Interface
2. Concrete Strategy
3. Context

**Recognition clue:** Multiple ways of performing the same task.

**Key principle:** Favor composition over inheritance.

**Design principle:** Open/Closed Principle.

**Common example:** Payment system with UPI, Card and PayPal.

**One-line interview answer:**

Strategy Pattern allows us to define multiple interchangeable algorithms, encapsulate them separately, and let a Context class use them through a common interface without depending on their concrete implementations.
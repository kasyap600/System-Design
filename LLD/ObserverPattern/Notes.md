# Observer Pattern

## Definition
Observer Pattern defines a one-to-many relationship between objects. When one object changes its state or produces an event, all its registered observers are automatically notified.

## Problem It Solves
Without Observer Pattern:
- The main object needs to know about individual subscribers.
- Notification logic is tightly coupled.
- Adding or removing subscribers requires modifying the main object.
- Managing multiple subscribers becomes difficult.

## Main Components
- **Subject:** Maintains a list of observers and notifies them when something changes.
- **Observer:** Defines a common interface for receiving updates.
- **Concrete Observer:** Implements the Observer interface and decides how to react to updates.
- **Concrete Subject:** Maintains state and triggers notifications when changes occur.

## How It Works
1. Observers subscribe to the Subject.
2. Subject maintains a list of registered observers.
3. An event or state change occurs in the Subject.
4. Subject notifies all registered observers.
5. Each observer independently reacts to the notification.
6. Observers can unsubscribe whenever they no longer want updates.

## Real-World Examples
- YouTube subscribers receive notifications when a new video is uploaded.
- Investors receive stock price updates.
- Weather displays update when weather conditions change.
- E-commerce customers receive order status notifications.
- Event listeners react to UI events.

## Advantages
- Loose coupling between Subject and Observers.
- Easily add or remove observers.
- Supports dynamic subscription and unsubscription.
- Follows the Open/Closed Principle.
- One event can notify multiple objects.

## Disadvantages
- Notifications can become difficult to manage with many observers.
- Notification order may not always be guaranteed.
- A slow observer may affect notification processing in synchronous implementations.
- Can create unexpected cascading updates if observers trigger further changes.

## When to Use
Use Observer Pattern when:
- One object needs to notify multiple objects about changes.
- Subscribers can dynamically subscribe and unsubscribe.
- You want to avoid tightly coupling the publisher to specific subscribers.
- You need an event-based communication system.

## When Not to Use
- When only one object needs to receive updates.
- When notifications are unnecessary or overly complicated.
- When a simple direct method call is sufficient.

## Key Interview Point
Observer Pattern allows the Subject to communicate with multiple observers through a common interface, without knowing their concrete implementations.

**Remember:** One Subject → Many Observers → Automatic notifications.
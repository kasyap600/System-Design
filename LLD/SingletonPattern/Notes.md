# Singleton Pattern

## 1. Definition
Singleton Pattern ensures that a class has only one instance and provides a global access point to that instance.

## 2. Problem It Solves
Without Singleton:
- Multiple objects of the same class can be created.
- Shared resources may have multiple independent instances.
- Managing shared configurations or state becomes difficult.

Singleton ensures that only one shared instance is created and accessed.

## 3. Main Components
- **Private Constructor:** Prevents other classes from creating objects directly.
- **Static Instance:** Holds the single instance of the class.
- **Public Static Access Method:** Provides a global way to access the instance.

## 4. How It Works
1. Make the constructor private.
2. Create a static instance inside the class.
3. Provide a public static method to return the instance.
4. Every caller gets the same object.

## 5. Types of Singleton Implementation

### Eager Initialization
- Instance is created when the class is loaded.
- Simple and thread-safe for normal class initialization.
- Instance is created even if it is never used.

### Lazy Initialization
- Instance is created only when requested.
- Saves unnecessary object creation.
- Basic implementation is not thread-safe.

### Synchronized Singleton
- Uses synchronization to prevent multiple threads from creating separate instances.
- Thread-safe through the synchronized access method.
- Can introduce synchronization overhead on every access.

### Bill Pugh Singleton
- Uses a static inner helper class.
- Instance is created lazily when the helper class is initialized.
- Thread-safe through Java class initialization.
- A clean and commonly recommended implementation.

## 6. Advantages
- Guarantees a single instance per class loader under normal use.
- Provides a shared access point.
- Avoids unnecessary duplicate objects.
- Useful for managing shared resources.

## 7. Disadvantages
- Introduces global shared state.
- Can make unit testing difficult.
- Can create concurrency issues if mutable state is not managed properly.
- Can lead to tight coupling when overused.

## 8. Real-World Examples
- Logger
- Configuration Manager
- Cache Manager
- Application Settings
- Feature Flag Manager
- Database Connection Pool Manager

## 9. When to Use
Use Singleton when:
- Exactly one shared instance is required.
- Multiple components need access to the same resource.
- You need centralized management of shared configuration or state.

## 10. When Not to Use
- When multiple independent instances are required.
- When dependency injection can provide a cleaner alternative.
- When global shared state makes testing or maintenance difficult.
- When the class has no genuine need for a single shared instance.

## 11. Important Interview Points
- Private constructor prevents direct object creation.
- Static instance stores the single object.
- Static access method provides access to the instance.
- Basic lazy initialization is not thread-safe.
- Eager initialization is thread-safe through Java class initialization.
- Bill Pugh Singleton provides lazy and thread-safe initialization.
- Singleton generally guarantees one instance per class loader, not across multiple JVMs.

**Remember:** Private constructor + Static instance + Public static access method = Singleton Pattern.
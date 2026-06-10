# 📚 Library Management System (CLI-Based)

A robust implementation of a library management system using Java, operated entirely through an interactive Command Line Interface (CLI). This project is purposefully designed to demonstrate the clean application of **SOLID principles** and the seamless integration of **8 Object-Oriented Design Patterns** (Creational, Structural, and Behavioral).

The application separates user responsibilities into two distinct roles: **Admin** (for textbook inventory management and system-wide transaction logging) and **Customer** (for flexible multi-criteria searching and stateful, event-driven borrowing/returning transactions).

---

## 🛠️ Architecture & Design Patterns

This system leverages a combination of 8 architectural design patterns to ensure the code remains *extensible* (easy to extend), *maintainable* (easy to modify), and *loosely coupled* (minimal inter-component dependencies):

### 1. Creational Patterns
* **Singleton (`LibraryDatabase` & `NotificationService`)**: Guarantees that only a single instance of the local database and the notification center exists throughout the application lifespan, maintaining strict data and transactional consistency.
* **Factory Method (`BookFactory`)**: Encapsulates the instantiation logic for book objects. The menu classes remain unaware of how to instantiate a `FictionBook` or a `NonFictionBook`, interacting purely through the factory interface.

### 2. Structural Patterns
* **Facade (`LibraryFacade`)**: Acts as a unified entry point that simplifies complex interactions among internal subsystems (database, factory, commands, and search strategies). This keeps the `Main` class remarkably clean and focused only on user I/O.
* **Decorator (`BookDecorator`)**: Dynamically attaches additional responsibilities and structural labels to book objects (such as wrapping them into `NewBookDecorator`, `RareBookDecorator`, or applying active fines via `FineDecorator`) at runtime without mutating the core `Book` abstract class.

### 3. Behavioral Patterns
* **Strategy (`SearchStrategy`)**: Encapsulates different book-filtering algorithms (searching by Title, Author, Topic/Genre, or Book Type) that can be swapped dynamically at runtime without cluttering the business logic with nested `if-else` blocks.
* **State (`BookState`)**: Manages the internal availability state of a book (`AvailableState` and `BorrowedState`). Behavioral rules and transactional permissions are driven directly by these state objects, removing hardcoded verification flags.
* **Command (`Command` & `CommandInvoker`)**: Encapsulates atomic transactional actions (`BorrowCommand` and `ReturnCommand`) as command objects. These are processed via the `CommandInvoker`, which maintains an explicit, descriptive execution history history.
* **Observer (`NotificationService` & `Member`)**: Implements an asynchronous, event-driven subscription broadcast. The `NotificationService` acts as a *Subject* that automatically fires alerts to all registered `Member` (*Observer*) objects on the console the exact moment a borrowed book is successfully returned.

---
# Running the Application
Execution via Terminal
Clone this repository to your local directory:

---

## 🗂️ Project Directory Structure

```text
src/
├── command/
│   ├── Command.java
│   ├── CommandInvoker.java
│   ├── BorrowCommand.java
│   └── ReturnCommand.java
├── core/
│   ├── LibraryDatabase.java
│   └── LibraryFacade.java
├── factory/
│   └── BookFactory.java
├── main/
│   └── Main.java
├── model/
│   ├── Book.java
│   ├── FictionBook.java
│   ├── NonFictionBook.java
│   └── Member.java
├── observer/
│   ├── Subject.java
│   ├── Observer.java
│   └── NotificationService.java
└── strategy/
    ├── SearchStrategy.java
    └── SearchByType.java
1. git clone https://github.com/brynwlsn/BookLibraryOOP.git
2. compile all the java file
3. run the main.java

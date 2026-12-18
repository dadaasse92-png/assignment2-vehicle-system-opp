# Assignment 2: Vehicle Management System (OOP in Java)

## A. Project Overview
This project is a **Vehicle Management System** written in Java. It demonstrates core Object-Oriented Programming (OOP) principles in a clean, practical way:

- **Abstraction:** `Vehicle` is an abstract class that defines shared state (`brand`, `year`) and required engine actions (`startEngine()`, `stopEngine()`) without forcing one single implementation for every vehicle.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, reusing shared attributes and behavior instead of duplicating code.
- **Method Overriding:** Each subclass provides its own `startEngine()` and `stopEngine()` behavior (for example, a smooth hybrid start for `Car`, a solo/sidecar note for `Motorcycle`, and heavy diesel/air-brake behavior for `Truck`).
- **Composition & Aggregation (Association):** Each `Vehicle` holds a `Driver` reference with safe `null` handling, and one `Driver` can be assigned to multiple vehicles (e.g., the same driver assigned to both `Car` and `Motorcycle`).

## B. Class Hierarchy

### 1. Abstract Superclass: `Vehicle`
- **Fields:** `brand` (`protected String`), `year` (`protected int`), `driver` (`private Driver`).
- **Abstract methods:** `startEngine()`, `stopEngine()`.
- **Concrete methods:** `displayInfo()`, `assignDriver(Driver)`, `displayDriverInfo()`, getters/setters with basic validation.

### 2. Subclasses (Inheritance)
All subclasses call `super(brand, year)` inside their constructors and override `startEngine()` and `stopEngine()`:
- **`Car`:** adds `doors` (`int`) and `fuelType` (`String`).
- **`Motorcycle`:** adds `hasSidecar` (`boolean`).
- **`Truck`:** adds `capacity` (`double`) and `numAxles` (`int`).

### 3. Association Class: `Driver`
- **Fields:** `name` (`private String`), `licenseNumber` (`private String`).
- **Methods:** `displayDriverInfo()`, getters/setters with validation.

### 4. Access Modifiers Used
- **`private`:** protects fields and internal state so external code cannot bypass validation.
- **`protected`:** allows subclasses (`Car`, `Motorcycle`, `Truck`) to read `brand` and `year` directly while keeping them hidden from unrelated classes.
- **`public`:** exposes constructors and operations needed by `Main`.

## C. Instructions to Compile and Run
Open a terminal inside `` and run:

```bash
javac *.java
java Main
```

Or run `Main.java` directly in **IntelliJ IDEA**.

## D. Screenshots & Diagrams
### Program Output
Console execution demonstrating polymorphic calls across `Vehicle[]` and assigned drivers:
(`docs/screenshots/uml-diagram.png`):

![Program Output]( uml-diagram.png)

## E. Reflection
Inheritance simplified the project by moving common attributes (`brand`, `year`) and shared display logic into `Vehicle` instead of repeating them across `Car`, `Motorcycle`, and `Truck`. Storing all instances in a single `Vehicle[]` array also made it possible to run every vehicle through one loop.

Method overriding made the output realistic while keeping the calling code simple: `Main` only calls `startEngine()` and `stopEngine()`, and Java dispatches the right subclass implementation at runtime.

Using `protected` and default (package-private) modifiers showed the trade-off between convenience and strict encapsulation. `protected` helped subclasses access parent fields cleanly, while overusing `protected` or relying on package-private defaults can weaken boundaries in larger codebases.

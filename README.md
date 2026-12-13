# Java OOP Practice: Payroll System

A simple Java console-based project built to practice **Object-Oriented Programming (OOP)** concepts, including abstract classes, inheritance, encapsulation, and polymorphism.

## Features

- Add new employees.
- Remove employees by ID.
- Display all employees.
- Calculate salaries based on employee types.
- Interactive console menu.

## OOP Concepts Used

- **Abstract Class (`Employee`):** Defines common employee attributes (`name`, `id`) and an abstract `calculateSalary()` method.
- **Inheritance:** `FullTimeEmployee` and `PartTimeEmployee` extend the `Employee` class.
- **Polymorphism:** Different employee types implement their own salary calculation logic and are managed through a single `ArrayList<Employee>`.
- **Encapsulation:** Private fields are accessed through getter methods such as `getName()` and `getId()`.
- **Method Overriding:** Subclasses provide their own implementations of `calculateSalary()`.
- **Separation of Concerns:** The project is organized into separate classes to keep employee models, payroll management, menu interactions, and application execution independent.

## Project Structure

```text
PayrollSystem/
├── Employee.java
├── FullTimeEmployee.java
├── PartTimeEmployee.java
├── PayrollSystem.java
├── PayrollMenu.java
└── Main.java
```

## How to Run

Make sure Java JDK is installed.

```bash
javac *.java
java Main
```

## Learning Outcomes

- Practiced designing classes and objects in Java.
- Understood abstract classes and abstract methods.
- Applied inheritance and method overriding.
- Practiced runtime polymorphism.
- Managed objects using `ArrayList`.
- Improved problem solving and code organization skills.

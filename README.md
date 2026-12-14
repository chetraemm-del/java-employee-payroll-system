# Payroll System

A Java console-based Payroll Management System that allows users to manage employees, calculate salaries, process payments, and generate payroll reports.

## Features

- Add Full-Time Employees
- Add Part-Time Employees
- Remove Employees by ID
- Display All Employees
- Calculate Employee Salaries
- Process Employee Payments
- Generate Payroll Reports
- Calculate Total Payroll and Employee Count

## OOP Concepts

This project demonstrates fundamental Object-Oriented Programming concepts in Java:

- **Encapsulation** – Protecting employee data using private fields and getters.
- **Inheritance** – Creating Full-Time and Part-Time employees from an abstract Employee class.
- **Abstraction** – Defining common employee behavior through an abstract class.
- **Polymorphism** – Managing different employee types through a common Employee reference.
- **Interfaces** – Using Payable and Reportable to define payment and reporting responsibilities.
- **Method Overriding** – Implementing specific salary calculations for each employee type.

## Project Structure

```text
PayrollSystem/
├── Model/
│   ├── Employee.java
│   ├── FullTimeEmployee.java
│   └── PartTimeEmployee.java
├── Interface/
│   ├── Payable.java
│   └── Reportable.java
├── Service/
│   └── PayrollSystem.java
├── Menu/
│   └── PayrollMenu.java
└── Main.java
```

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Scanner

## How to Run

1. Clone this repository:

2. Open the project in your Java IDE.

3. Run `Main.java`.

4. Follow the console menu to manage employees and payroll operations.

## Project Reflection

I created this project to strengthen my understanding of Java and Object-Oriented Programming. Through this project, I practiced working with abstract classes, inheritance, interfaces, polymorphism, and Java collections while building a simple payroll management system.
package Menu;

import Model.FullTimeEmployee;
import Model.PartTimeEmployee;
import Service.PayrollSystem;

import java.util.Scanner;

public class PayrollMenu {
    private final PayrollSystem payroll;
    private final Scanner scanner;

    public PayrollMenu(PayrollSystem payroll) {
        this.payroll = payroll;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            printMenu();
            choice = readChoice();

            switch (choice) {
                case 1 -> addFullTimeEmployee();
                case 2 -> addPartTimeEmployee();
                case 3 -> removeEmployeeById();
                case 4 -> displayAllEmployees();
                case 5 -> payroll.processAllPayments();
                case 6 -> payroll.generateReport();
                case 7 -> System.out.println("Exiting Payroll System.");
                default -> System.out.println("Invalid option. Choose between 1 and 7.");
            }
            System.out.println();
        } while (choice != 7);

        scanner.close();
    }

    private void printMenu() {
        System.out.println("===== PAYROLL SYSTEM MENU =====");
        System.out.println("1. Add Full-Time Employee");
        System.out.println("2. Add Part-Time Employee");
        System.out.println("3. Remove Employee by ID");
        System.out.println("4. Display All Employees");
        System.out.println("5. Process All Payments");
        System.out.println("6. Generate Payroll Report");
        System.out.println("7. Exit");
    }

    private void addFullTimeEmployee() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter ID: ");
        int id = readInt();
        System.out.print("Enter Monthly Salary: ");
        double monthlySalary = readDouble();

        payroll.addEmployee(new FullTimeEmployee(name, id, monthlySalary));
        System.out.println("Full-time employee added.");
    }

    private void addPartTimeEmployee() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter ID: ");
        int id = readInt();
        System.out.print("Enter Hours Worked: ");
        int hoursWorked = readInt();
        System.out.print("Enter Hourly Rate: ");
        double hourlyRate = readDouble();

        payroll.addEmployee(new PartTimeEmployee(name, id, hoursWorked, hourlyRate));
        System.out.println("Part-time employee added.");
    }

    private void removeEmployeeById() {
        System.out.print("Enter Employee ID to remove: ");
        int id = readInt();
        payroll.removeEmployee(id);
    }

    private void displayAllEmployees() {
        System.out.println("--- Employee List ---");
        payroll.displayEmployees();
    }

    private int readChoice() {
        System.out.print("Enter choice: ");
        return readInt();
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
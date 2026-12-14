package Model;

import Interface.Payable;
import Interface.Reportable;

public class FullTimeEmployee extends Employee
        implements Payable, Reportable {

    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public double getPaymentAmount() {
        return monthlySalary;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payment for " + getName());
    }

    @Override
    public void generateReport() {
        System.out.println("Employee: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Monthly Salary: $" + monthlySalary);
    }
}
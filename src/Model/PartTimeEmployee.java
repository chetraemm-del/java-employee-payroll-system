package Model;

import Interface.Payable;

public class PartTimeEmployee extends Employee implements Payable {

    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double getPaymentAmount() {
        return calculateSalary();
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payment for " + getName());
    }
}
package Model;

import Interface.Payable;

public class FullTimeEmployee extends Employee implements Payable {
    private double monthlySalary;
    public FullTimeEmployee(String name, int id, double monthlySalary){
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    @Override
    public double calculateSalary(){
        return monthlySalary;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payment for " + getName());
    }
}

package Service;
import Interface.Payable;
import Interface.Reportable;
import Model.Employee;
import java.util.ArrayList;

public class PayrollSystem implements Reportable {
    private ArrayList<Employee> employees;
    public PayrollSystem(){
        employees = new ArrayList<>();
    }
    public void addEmployee(Employee employee){
        employees.add(employee);
    }
    public void removeEmployee(int id) {
        Employee employeeToRemove = null;

        for(Employee employee : employees) {
            if(employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }

        if(employeeToRemove != null) {
            employees.remove(employeeToRemove);
        } else {
            System.out.println("Employee not found!");
        }
    }
    public void displayEmployees(){
        for(Employee employee : employees){
            System.out.println(employee);
        }
    }

    public void processAllPayments() {

        for (Employee employee : employees) {

            if (employee instanceof Payable) {

                Payable payable = (Payable) employee;

                System.out.println(
                        "Payment Amount: $" + payable.getPaymentAmount()
                );

                payable.processPayment();
            }
        }
    }


    @Override
    public void generateReport() {

        System.out.println("===== PAYROLL REPORT =====");

        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println("-------------------------");
        System.out.println("Total Employees :" + employees.size());
        double totalPayroll = 0;
        for (Employee employee : employees) {
            totalPayroll = totalPayroll + employee.calculateSalary();
        }
        System.out.println("Total Payroll: " + totalPayroll);
        System.out.println("==========================");
    }
}


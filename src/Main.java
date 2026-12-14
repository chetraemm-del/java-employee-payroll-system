import Interface.Payable;
import Menu.PayrollMenu;
import Model.FullTimeEmployee;
import Model.PartTimeEmployee;
import Service.PayrollSystem;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payroll = new PayrollSystem();
        payroll.addEmployee(new FullTimeEmployee("Alice Johnson", 101, 4500.00));
        payroll.addEmployee(new FullTimeEmployee("Bob Smith", 102, 5200.00));
        payroll.addEmployee(new PartTimeEmployee("Charlie Brown", 103, 80, 22.50));
        payroll.addEmployee(new PartTimeEmployee("Diana Prince", 104, 100, 25.00));
        payroll.addEmployee(new FullTimeEmployee("Ethan Hunt", 105, 6000.00));
        Payable[] payments = {
                new FullTimeEmployee("Alice Johnson", 101, 4500.00),
                new PartTimeEmployee("Charlie Brown", 103, 80, 22.50)
        };

        for (Payable payment : payments) {
            payment.processPayment();
        }
        PayrollMenu menu = new PayrollMenu(payroll);
        menu.start();
    }
}
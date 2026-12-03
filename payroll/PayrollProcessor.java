package payroll;

import java.util.ArrayList;
import model.Employee;

public class PayrollProcessor implements Runnable {
    private ArrayList<Employee> employees;
    private double totalPayroll;

    public PayrollProcessor(ArrayList<Employee> employees) {
        this.employees = employees;
        this.totalPayroll = 0;
    }

    private synchronized void addToTotal(double amount) {
        totalPayroll += amount;
    }

    @Override
    public void run() {
        for (Employee employee : employees) {
            addToTotal(employee.calculateSalary().getNetSalary());
        }
    }

    public double getTotalPayroll() { return totalPayroll; }
}

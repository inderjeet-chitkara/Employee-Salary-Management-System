import java.util.ArrayList;
import java.util.Scanner;
import model.Employee;
import model.PermanentEmployee;
import model.ContractEmployee;
import model.SalaryDetails;
import service.EmployeeManager;
import exception.DuplicateEmployeeException;
import payroll.PayrollProcessor;
import util.InputHelper;

public class Main {
    private static EmployeeManager manager = new EmployeeManager();
    private static Scanner scanner = new Scanner(System.in);
    private static InputHelper input = new InputHelper(scanner);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   EMPLOYEE SALARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1: addEmployee(); break;
                case 2: manager.displayAll(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: generateSalarySlip(); break;
                case 7: calculateTotalPayroll(); break;
                case 8: manager.sortBySalary(true); break;
                case 9: manager.sortBySalary(false); break;
                case 10: manager.displayPayrollByDepartment(); break;
                case 11:
                    System.out.println("Total employees: " + Employee.getEmployeeCount());
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default: System.out.println("Invalid choice. Please select from the menu.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Generate Salary Slip");
        System.out.println("7. Calculate Total Company Payroll");
        System.out.println("8. Sort Employees by Salary (Ascending)");
        System.out.println("9. Sort Employees by Salary (Descending)");
        System.out.println("10. Payroll Summary by Department");
        System.out.println("11. Display Employee Count");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void addEmployee() {
        System.out.println("\n1. Permanent Employee  2. Contract Employee");
        int type = input.readInt("Select employee type: ");
        if (type != 1 && type != 2) { System.out.println("Invalid employee type."); return; }
        int id = input.readInt("Employee ID: ");
        if (id <= 0) { System.out.println("Employee ID must be positive."); return; }
        String name = input.readText("Name: ");
        String department = input.readText("Department: ");
        String designation = input.readText("Designation: ");
        double salary = input.readPositiveDouble("Basic Salary (Rs.): ");
        Employee employee = type == 1
                ? new PermanentEmployee(id, name, department, designation, salary)
                : new ContractEmployee(id, name, department, designation, salary);
        try {
            manager.addEmployee(employee);
            System.out.println("Employee added successfully.");
        } catch (DuplicateEmployeeException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void searchEmployee() {
        int id = input.readInt("Enter employee ID to search: ");
        manager.displayEmployee(manager.searchEmployee(id));
    }

    private static void updateEmployee() {
        int id = input.readInt("Enter employee ID to update: ");
        if (manager.searchEmployee(id) == null) { System.out.println("Employee not found."); return; }
        String name = input.readText("New name: ");
        String department = input.readText("New department: ");
        String designation = input.readText("New designation: ");
        double salary = input.readPositiveDouble("New basic salary (Rs.): ");
        if (manager.updateEmployee(id, name, department, designation, salary))
            System.out.println("Employee updated successfully.");
    }

    private static void deleteEmployee() {
        int id = input.readInt("Enter employee ID to delete: ");
        System.out.println(manager.deleteEmployee(id) ? "Employee deleted successfully." : "Employee not found.");
    }

    private static void generateSalarySlip() {
        int id = input.readInt("Enter employee ID: ");
        Employee employee = manager.searchEmployee(id);
        if (employee == null) { System.out.println("Employee not found."); return; }
        SalaryDetails details = employee.calculateSalary();
        details.printSlip(employee.getName(), employee.getEmployeeId(), employee.getEmployeeType());
    }

    private static void calculateTotalPayroll() {
        ArrayList<Employee> snapshot = manager.getEmployeeSnapshot();
        if (snapshot.isEmpty()) { System.out.println("No employees available for payroll."); return; }
        PayrollProcessor processor = new PayrollProcessor(snapshot);
        Thread payrollThread = new Thread(processor);
        System.out.println("Processing payroll in a separate thread...");
        payrollThread.start();
        try {
            payrollThread.join();
            System.out.printf("Total company net payroll: Rs. %.2f%n", processor.getTotalPayroll());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Payroll processing was interrupted.");
        }
    }
}

package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeMap;
import model.Employee;
import exception.DuplicateEmployeeException;

public class EmployeeManager {
    private ArrayList<Employee> employees = new ArrayList<Employee>();
    private HashSet<Integer> employeeIds = new HashSet<Integer>();
    private HashMap<Integer, Employee> employeeMap = new HashMap<Integer, Employee>();

    public void addEmployee(Employee employee) throws DuplicateEmployeeException {
        if (employeeIds.contains(employee.getEmployeeId())) {
            throw new DuplicateEmployeeException("Employee ID already exists.");
        }
        employees.add(employee);
        employeeIds.add(employee.getEmployeeId());
        employeeMap.put(employee.getEmployeeId(), employee);
        Employee.increaseEmployeeCount();
    }

    public Employee searchEmployee(int id) { return employeeMap.get(id); }

    public boolean updateEmployee(int id, String name, String department, String designation, double salary) {
        Employee employee = employeeMap.get(id);
        if (employee == null) return false;
        employee.updateDetails(name, department, designation, salary);
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = employeeMap.remove(id);
        if (employee == null) return false;
        employeeIds.remove(id);
        employees.remove(employee);
        Employee.decreaseEmployeeCount();
        return true;
    }

    public void displayAll() {
        if (employees.isEmpty()) { System.out.println("No employee records found."); return; }
        printHeader();
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) iterator.next().display();
    }

    public void displayEmployee(Employee employee) {
        if (employee == null) { System.out.println("Employee not found."); return; }
        printHeader();
        employee.display();
    }

    private void printHeader() {
        System.out.printf("%-8s %-20s %-16s %-18s %-16s %-12s%n", "ID", "Name", "Department", "Designation", "Basic Salary", "Type");
        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    public void sortBySalary(final boolean ascending) {
        ArrayList<Employee> sorted = new ArrayList<Employee>(employees);
        Collections.sort(sorted, new Comparator<Employee>() {
            @Override
            public int compare(Employee first, Employee second) {
                int result = Double.compare(first.calculateSalary().getNetSalary(), second.calculateSalary().getNetSalary());
                return ascending ? result : -result;
            }
        });
        if (sorted.isEmpty()) { System.out.println("No employee records found."); return; }
        printHeader();
        for (Employee employee : sorted) employee.display();
    }

    public ArrayList<Employee> getEmployeeSnapshot() { return new ArrayList<Employee>(employees); }

    public void displayPayrollByDepartment() {
        if (employees.isEmpty()) { System.out.println("No employee records found."); return; }
        TreeMap<String, Double> departmentTotals = new TreeMap<String, Double>();
        for (Employee employee : employees) {
            String department = employee.getDepartment();
            double current = departmentTotals.containsKey(department) ? departmentTotals.get(department) : 0;
            departmentTotals.put(department, current + employee.calculateSalary().getNetSalary());
        }
        System.out.println("\n--- Net Payroll Summary by Department ---");
        for (String department : departmentTotals.keySet()) {
            System.out.printf("%-22s Rs. %.2f%n", department, departmentTotals.get(department));
        }
    }
}

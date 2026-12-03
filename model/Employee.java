package model;

import payroll.SalaryCalculable;

public abstract class Employee implements SalaryCalculable {
    private int employeeId;
    private String name;
    private String department;
    private String designation;
    private double basicSalary;
    private static int employeeCount = 0;

    public Employee(int employeeId, String name, String department, String designation, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public double getBasicSalary() { return basicSalary; }
    public static int getEmployeeCount() { return employeeCount; }
    public static void increaseEmployeeCount() { employeeCount++; }
    public static void decreaseEmployeeCount() { if (employeeCount > 0) employeeCount--; }

    public void updateDetails(String name, String department, String designation, double basicSalary) {
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public abstract String getEmployeeType();

    public void display() {
        System.out.printf("%-8d %-20s %-16s %-18s Rs. %-12.2f %-12s%n",
                employeeId, name, department, designation, basicSalary, getEmployeeType());
    }
}

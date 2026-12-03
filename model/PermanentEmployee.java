package model;

public class PermanentEmployee extends Employee {
    public PermanentEmployee(int id, String name, String department, String designation, double basicSalary) {
        super(id, name, department, designation, basicSalary);
    }

    @Override
    public SalaryDetails calculateSalary() {
        double basic = getBasicSalary();
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double ta = 2000;
        double gross = basic + hra + da + ta;
        double pf = basic * 0.12;
        double tax = gross > 50000 ? gross * 0.05 : 0;
        return new SalaryDetails(basic, hra, da, ta, pf, tax);
    }

    @Override
    public String getEmployeeType() { return "Permanent"; }
}

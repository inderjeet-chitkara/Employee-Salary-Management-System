package model;

public class ContractEmployee extends Employee {
    public ContractEmployee(int id, String name, String department, String designation, double basicSalary) {
        super(id, name, department, designation, basicSalary);
    }

    // Project rule: lower allowances, no PF deduction, and 2% tax above Rs. 50,000 gross.
    @Override
    public SalaryDetails calculateSalary() {
        double basic = getBasicSalary();
        double hra = basic * 0.10;
        double da = basic * 0.05;
        double ta = 1000;
        double gross = basic + hra + da + ta;
        double pf = 0;
        double tax = gross > 50000 ? gross * 0.02 : 0;
        return new SalaryDetails(basic, hra, da, ta, pf, tax);
    }

    @Override
    public String getEmployeeType() { return "Contract"; }
}

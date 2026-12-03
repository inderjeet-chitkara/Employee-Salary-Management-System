package model;

public class SalaryDetails {
    private double basic, hra, da, ta, pf, tax;

    public SalaryDetails(double basic, double hra, double da, double ta, double pf, double tax) {
        this.basic = basic;
        this.hra = hra;
        this.da = da;
        this.ta = ta;
        this.pf = pf;
        this.tax = tax;
    }

    public double getGrossSalary() { return basic + hra + da + ta; }
    public double getNetSalary() { return getGrossSalary() - pf - tax; }
    public double getBasic() { return basic; }
    public double getHra() { return hra; }
    public double getDa() { return da; }
    public double getTa() { return ta; }
    public double getPf() { return pf; }
    public double getTax() { return tax; }

    public void printSlip(String employeeName, int employeeId, String employeeType) {
        StringBuilder slip = new StringBuilder();
        slip.append("\n========== SALARY SLIP ==========\n");
        slip.append("Employee ID   : ").append(employeeId).append("\n");
        slip.append("Name          : ").append(employeeName).append("\n");
        slip.append("Employee Type : ").append(employeeType).append("\n");
        slip.append(String.format("Basic Salary  : Rs. %.2f%n", basic));
        slip.append(String.format("HRA           : Rs. %.2f%n", hra));
        slip.append(String.format("DA            : Rs. %.2f%n", da));
        slip.append(String.format("TA            : Rs. %.2f%n", ta));
        slip.append(String.format("Gross Salary  : Rs. %.2f%n", getGrossSalary()));
        slip.append(String.format("PF Deduction  : Rs. %.2f%n", pf));
        slip.append(String.format("Tax           : Rs. %.2f%n", tax));
        slip.append(String.format("Net Salary    : Rs. %.2f%n", getNetSalary()));
        slip.append("=================================\n");
        System.out.println(slip.toString());
    }
}

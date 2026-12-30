package NgoNghiaPhat.Bai5;

public class BasePlusCommissionEmployee extends CommissionEmployee {
    private double baseSalary;

    public BasePlusCommissionEmployee() {}

    public BasePlusCommissionEmployee(String firstName, String lastName,
                                      String socialSecurityNumber,
                                      double grossSales, double commissionRate,
                                      double baseSalary) {
        super(firstName, lastName, socialSecurityNumber, grossSales, commissionRate);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    @Override
    public double earnings() {
        // (commissionRate * grossSales) + baseSalary
        return super.earnings() + baseSalary;
    }

    @Override
    public String toString() {
        return "base salaried commission employee: " + 
               getFirstName() + " " + getLastName() +
               "\nsocial security number: " + getSocialSecurityNumber() +
               "\ngross sales: " + grossSales +
               "; commission rate: " + commissionRate +
               "; base salary: " + baseSalary;
    }
}
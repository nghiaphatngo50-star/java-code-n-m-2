package NgoNghiaPhat.Bai5;

public class CommissionEmployee extends Employee {
    protected double grossSales;
    protected double commissionRate;

    public CommissionEmployee() {}

    public CommissionEmployee(String firstName, String lastName,
                              String socialSecurityNumber,
                              double grossSales, double commissionRate) {
        super(firstName, lastName, socialSecurityNumber);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() { return grossSales; }
    public void setGrossSales(double grossSales) { this.grossSales = grossSales; }

    public double getCommissionRate() { return commissionRate; }
    public void setCommissionRate(double commissionRate) { this.commissionRate = commissionRate; }

    @Override
    public double earnings() {
        return commissionRate * grossSales;
    }

    @Override
    public String toString() {
        return "commission employee: " + super.toString() +
               "\ngross sales: " + grossSales +
               "; commission rate: " + commissionRate;
    }
}
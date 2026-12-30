package NgoNghiaPhat.Bai5;

public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee() {}

    public SalariedEmployee(String firstName, String lastName,
                            String socialSecurityNumber, double weeklySalary) {
        super(firstName, lastName, socialSecurityNumber);
        this.weeklySalary = weeklySalary;
    }

    public double getWeeklySalary() { return weeklySalary; }
    public void setWeeklySalary(double weeklySalary) { this.weeklySalary = weeklySalary; }

    @Override
    public double earnings() {
        return weeklySalary;
    }

    @Override
    public String toString() {
        return "salaried employee: " + super.toString() +
               "\nweekly salary: " + weeklySalary;
    }
}
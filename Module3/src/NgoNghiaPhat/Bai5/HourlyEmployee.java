package NgoNghiaPhat.Bai5;

public class HourlyEmployee extends Employee {
    private double wage;
    private double hours;

    public HourlyEmployee() {}

    public HourlyEmployee(String firstName, String lastName,
                          String socialSecurityNumber, double wage, double hours) {
        super(firstName, lastName, socialSecurityNumber);
        this.wage = wage;
        this.hours = hours;
    }

    public double getWage() { return wage; }
    public void setWage(double wage) { this.wage = wage; }

    public double getHours() { return hours; }
    public void setHours(double hours) { this.hours = hours; }

    @Override
    public double earnings() {
        if (hours <= 40) {
            return wage * hours;
        } else {
            return 40 * wage + (hours - 40) * wage * 1.5;
        }
    }

    @Override
    public String toString() {
        return "hourly employee: " + super.toString() +
               "\nhourly wage: " + wage + "; hours worked: " + hours;
    }
}
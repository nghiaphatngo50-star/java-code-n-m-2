package NgoNghiaPhat.Bai5;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[4];

        employees[0] = new SalariedEmployee(
                "John", "Smith", "111-11-1111", 800.00);

        employees[1] = new HourlyEmployee(
                "Karen", "Price", "222-22-2222", 16.75, 40);

        employees[2] = new CommissionEmployee(
                "Sue", "Jones", "333-33-3333", 10000, 0.06);

        employees[3] = new BasePlusCommissionEmployee(
                "Bob", "Lewis", "444-44-4444", 5000, 0.04, 300);

        System.out.println("===== DANH SACH NHAN VIEN VA LUONG =====\n");

        for (Employee e : employees) {
            System.out.println(e);
            System.out.printf("earned: $%,.2f%n%n", e.earnings());
        }
    }
}
package NgoNghiaPhat.Bai5;

public abstract class Employee {
    protected String firstName;
    protected String lastName;
    protected String socialSecurityNumber;

    public Employee() {}

    public Employee(String firstName, String lastName, String socialSecurityNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSocialSecurityNumber() { return socialSecurityNumber; }
    public void setSocialSecurityNumber(String ssn) { this.socialSecurityNumber = ssn; }

    public abstract double earnings();

    @Override
    public String toString() {
        return firstName + " " + lastName +
               "\nsocial security number: " + socialSecurityNumber;
    }
}
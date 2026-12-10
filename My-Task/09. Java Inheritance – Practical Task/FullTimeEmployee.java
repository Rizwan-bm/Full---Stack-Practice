// Child Class
public class FullTimeEmployee extends Employee {
    private final double monthlySalary;

    // Calls the Employee parent's no-argument constructor
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(id, name);
        this.monthlySalary = monthlySalary;
    }


    // Returns the fixed monthly salary for full-time staff
    public double calculateSalary() {
        return monthlySalary;
    }

    public void displayDetails() {
        displayInfo();
        System.out.println("Type         : Full-Time");
        System.out.println("Salary       : " + calculateSalary());
        System.out.println("--------------------------------");
    }
}
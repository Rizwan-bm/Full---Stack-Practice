import java.util.Scanner;

public class SalaryCalculator {
    public static void main(String[] args) {

        try (Scanner scan = new Scanner(System.in)) {

            System.out.print("Enter Basic Salary: ");
            double basicSalary = scan.nextDouble();

            System.out.print("Enter Total Allowances: ");
            double allowances = scan.nextDouble();

            double grossSalary = basicSalary + allowances;
            double tax;

            // Progressive tax calculation
            if (grossSalary > 100000) {
                tax = grossSalary * 0.15; // 15% tax for gross salary above 100,000
            } else if (grossSalary > 50000) {
                tax = grossSalary * 0.10; // 10% tax for gross salary above 50,000
            } else {
                tax = 0; // Tax-free for 50,000 and below
            }

            double netSalary = grossSalary - tax;

            System.out.println("\n--- Salary Breakdown ---");
            System.out.println("Gross Salary: " + grossSalary);
            System.out.println("Tax Deduction: " + tax);
            System.out.println("Net Salary: " + netSalary);
        }
    }
}
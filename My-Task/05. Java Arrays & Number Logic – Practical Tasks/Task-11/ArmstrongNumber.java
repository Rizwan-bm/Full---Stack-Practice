import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            
            if (num < 0) {
                System.out.println(num + " is not an Armstrong number.");
                input.close();
                return;
            }
            
            // Count how many digits the number has using a while loop
            int digits = 0;
            int temp = num;
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }
            
            // Edge case: 0 has 1 digit (0^1 = 0)
            if (num == 0) {
                digits = 1;
            }
            
            // Sum each digit raised to the power of total digits using a while loop
            int sum = 0;
            temp = num;
            while (temp > 0) {
                int digit = temp % 10;
                
                int power = 1;
                int count = 0;
                while (count < digits) {
                    power *= digit;
                    count++;
                }
                
                sum += power;
                temp = temp / 10;
            }
            
            if (sum == num) {
                System.out.println(num + " is an Armstrong number.");
            } else {
                System.out.println(num + " is not an Armstrong number.");
            }
        }
    }
}
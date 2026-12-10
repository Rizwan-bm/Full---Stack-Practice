import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            
            boolean isPrime = true;
            
            // Numbers less than or equal to 1 are not prime
            if (num <= 1) {
                isPrime = false;
            } else {
                // Only need to check up to the square root of num
                for (int i = 2; i * i <= num; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            
            if (isPrime) {
                System.out.println(num + " is a prime number.");
            } else {
                System.out.println(num + " is not a prime number.");
            }
        }
    }
}
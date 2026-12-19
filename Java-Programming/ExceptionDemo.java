
public class ExceptionDemo {

    public static void main(String[] args) {
        try {
            int a = 10 / 0;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }

        String ab = null;
        System.out.println(ab); // Prints "null"

        try {
            if (ab == null) {
                throw new NullPointerException("String is null");
            }
            System.out.println(ab.length());
        } catch (NullPointerException e) {
            System.out.println("String is null");
        }
    }
}
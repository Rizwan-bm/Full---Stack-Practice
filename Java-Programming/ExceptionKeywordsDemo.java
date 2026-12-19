public class ExceptionKeywordsDemo {

    // throws: declares that this method may throw an IllegalArgumentException
    public static void validateAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            // throw: explicitly creates and throws the exception object
            throw new IllegalArgumentException("Age must be 18 or older to register.");
        }
        System.out.println("Registration allowed for age: " + age);
    }

    public static void main(String[] args) {
        int[] testAges = {22, 15};

        for (int age : testAges) {
            // try: wraps code that might throw an exception
            try {
                validateAge(age);
            }
            // catch: handles the thrown exception so the program continues
            catch (IllegalArgumentException e) {
                System.out.println("Caught error: " + e.getMessage());
            }
            // finally: always runs whether an exception occurred or not
            finally {
                System.out.println("Cleanup/audit check finished for age " + age + ".\n");
            }
        }
    }
}
public class ExceptionKeywordsDemo {

  
    public static void validateAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            
            throw new IllegalArgumentException("Age must be 18 or older to register.");
        }
        System.out.println("Registration allowed for age: " + age);
    }

    public static void main(String[] args) {
        int[] testAges = {21, 15};

        for (int age : testAges) {
           
            try {
                validateAge(age);
            }
         
            catch (IllegalArgumentException e) {
                System.out.println("Caught error: " + e.getMessage());
            }

            finally {
                System.out.println("Cleanup/audit check finished for age " + age + ".\n");
            }
        }
    }
}
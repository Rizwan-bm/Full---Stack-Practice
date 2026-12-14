public class Mobilephoneselection {
    public static void main(String[] args) {
        String[] mobilePhones = {"iPhone 13", "Samsung Galaxy S21", "Google Pixel 6", "OnePlus 9", "Xiaomi Mi 11"};
        
        System.out.println("Available Mobile Phones:");
        for (int i = 0; i < mobilePhones.length; i++) {
            System.out.println((i + 1) + ". " + mobilePhones[i]);
        }
        
        // Simulating user selection
        int userSelection = 2; // Let's say the user selects the second phone
        
        if (userSelection > 0 && userSelection <= mobilePhones.length) {
            System.out.println("You have selected: " + mobilePhones[userSelection - 1]);
        } else {
            System.out.println("Invalid selection. Please choose a valid option.");
        }
    }
}
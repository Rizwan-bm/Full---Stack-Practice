
public class MobilePhonePurchase {

	public static void main(String [] args) {
		Smartphone phone1 = new Smartphone("Pixel 9", 799.00, 128);
		phone1.showWarrantyPolicy(); // Calls final method from base class
		phone1.displaySpecs();

		// phone1.serialNumber = "NEW-999"; // Compile error: cannot reassign final variable

		System.out.println("---");

		// Using the final class
		PhoneDiscountCalculator calculator = new PhoneDiscountCalculator();
		double finalPrice = calculator.applyFestivalOffer(phone1.price);
		System.out.println("Discounted Price: $" + finalPrice);
	}

}

class MobilePhone {
	// 1. final variable: unique serial/model identifier cannot be changed once set
	final String modelName;
	final double price;

	public MobilePhone(String modelName, double price) {
		this.modelName = modelName;
		this.price = price;
	}

	// 2. final method: warranty rule is fixed and cannot be overridden by subclasses
	public final void showWarrantyPolicy() {
		System.out.println("Warranty: 1-Year Standard Manufacturer Warranty");
	}

	public void displaySpecs() {
		System.out.println("Model: " + modelName + " | Price: $" + price);
	}
}

class Smartphone extends MobilePhone {
	final int storageGB;

	public Smartphone(String modelName, double price, int storageGB) {
		super(modelName, price);
		this.storageGB = storageGB;
	}

	@Override
	public void displaySpecs() {
		System.out.println("Smartphone: " + modelName + " (" + storageGB + "GB) - $" + price);
	}

	// Attempting to override showWarrantyPolicy() here would cause a compile error
}

// 3. final class: pricing/discount rules cannot be extended or altered via inheritance
final class PhoneDiscountCalculator {
	public double applyFestivalOffer(double originalPrice) {
		final double discountRate = 0.10; // final local variable (10% off)
		return originalPrice - (originalPrice * discountRate);
	}
}


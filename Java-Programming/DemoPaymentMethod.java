/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


class DemoPaymentMethod {

    static boolean isValidAmount(double amount) {
        return !Double.isNaN(amount) && !Double.isInfinite(amount) && amount > 0;
    }

    public void printReceipt(double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Invalid payment amount");
            return;
        }
        System.out.printf("Payment receipt: $%.2f%n", amount);
    }

}

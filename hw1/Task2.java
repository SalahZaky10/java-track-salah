package hw1;

public class Task2 {
    public static void main(String[] args) {
        double price = 149.99;
        int quantity = 3;
        double discountPercent = 10;

        double totalBeforeDiscount = price * quantity;
        double discountAmount = totalBeforeDiscount * discountPercent / 100.0;
        double totalAfterDiscount = totalBeforeDiscount - discountAmount;

        System.out.println("Total before discount: " + totalBeforeDiscount);
        System.out.println("Discount amount: " + discountAmount);
        System.out.printf("Total after discount: %.3f%n", totalAfterDiscount);

        int totalAsInt = (int) totalAfterDiscount; // explicit cast: double -> int

        System.out.printf("Total after discount as double: %.3f%n", totalAfterDiscount);
        System.out.println("Total after discount as int: " + totalAsInt);

        System.out.println("7 / 2 = " + (7 / 2));
        System.out.println("7 / 2.0 = " + (7 / 2.0));
        System.out.println("7 % 2 = " + (7 % 2));

        /* 7 / 2 gives 3 because both numbers are integers,
           so Java uses integer division and removes the decimal part.
           7 / 2.0 gives 3.5 because 2.0 is a double,
           so Java uses floating-point division. */

        boolean expensive = totalAfterDiscount > 300 && quantity >= 3;
        System.out.println("Expensive? " + expensive);
    }
}

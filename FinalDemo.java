// Final class
final class Utility {
    public static int square(int num) {
        return num * num;
    }

    public static int cube(int num) {
        return num * num * num;
    }
}

// Parent class
class Bank {
    public final double calcInt(double amount) {
        return amount * 0.08;   // 8% interest
    }
}

// Child class (cannot override calcInt because it is final)
class SBI extends Bank {
    // public double calcInt(double amount) { } // Not allowed
}

// Main class
public class FinalDemo {
    public static void main(String[] args) {

        // Final variable
        final double PI = 3.14159;

        double radius = 7;
        double area = PI * radius * radius;

        System.out.println("Area of Circle = " + area);

        SBI sbi = new SBI();

        double amount = 10000;
        double interest = sbi.calcInt(amount);

        System.out.println("Amount = " + amount);
        System.out.println("Interest = " + interest);

        // Using final class methods
        System.out.println("Square of 5 = " + Utility.square(5));
        System.out.println("Cube of 5 = " + Utility.cube(5));
    }
}
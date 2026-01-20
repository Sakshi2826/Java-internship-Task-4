import java.util.Scanner;

/**
 * Modular Calculator Application
 * Demonstrates method design, overloading, exception handling,
 * return values, and pass-by-value behavior.
 */
public class ModularCalculator {

    // Addition
    static int add(int a, int b) {
        return a + b;
    }

    // Method overloading (double parameters)
    static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    static int multiply(int a, int b) {
        return a * b;
    }

    // Division with exception handling
    static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) a / b;
    }

    // Utility method to demonstrate pass-by-value
    static void changeValue(int x) {
        x = 100;
        System.out.println("Inside method, value = " + x);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        System.out.println("\nAddition: " + add(num1, num2));
        System.out.println("Subtraction: " + subtract(num1, num2));
        System.out.println("Multiplication: " + multiply(num1, num2));

        try {
            System.out.println("Division: " + divide(num1, num2));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Method overloading demonstration
        System.out.println("\nAddition (double): " + add(5.5, 4.5));

        // Pass-by-value demonstration
        int value = 50;
        System.out.println("\nBefore method call, value = " + value);
        changeValue(value);
        System.out.println("After method call, value = " + value);

        sc.close();
    }
}

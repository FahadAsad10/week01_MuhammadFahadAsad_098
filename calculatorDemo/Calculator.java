
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        return a / b;
    }

    // Additional operation 1
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Additional operation 2
    public double modulus(double a, double b) {
        return a % b;
    }
}
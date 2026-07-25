
public class Main {

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(10, 5));
        System.out.println("Subtraction: " + calc.subtract(10, 5));
        System.out.println("Multiplication: " + calc.multiply(10, 5));
        System.out.println("Division: " + calc.divide(10, 5));

        // Edge case
        calc.divide(10, 0);

        // New operations
        System.out.println("Power: " + calc.power(2, 5));
        System.out.println("Modulus: " + calc.modulus(17, 5));
    }
}
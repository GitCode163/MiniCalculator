import java.util.Scanner;

public class MiniCalculator {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("=== Mini Calculator ===");

        System.out.print("First number: ");
        double a = scan.nextDouble();

        System.out.print("Second number: ");
        double b = scan.nextDouble();

        System.out.println("Choose an operation:");
        System.out.println("1. +");
        System.out.println("2. -");
        System.out.println("3. *");
        System.out.println("4. /");
        System.out.print("Your choice: ");
        int op = scan.nextInt();

        double result = 0;

        switch (op) {
            case 1:
                result = a + b;
                break;
            case 2:
                result = a - b;
                break;
            case 3:
                result = a * b;
                break;
            case 4:
                result = a / b;
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("Result: " + result);
    }
}

import java.util.Scanner; // Import Scanner class for input

public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take first number from user
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        // Take second number from user
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Calculate sum
        int sum = num1 + num2;

        // Print result
        System.out.println("The sum is: " + sum);

        sc.close(); // Close the scanner
    }
}

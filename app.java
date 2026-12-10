import java.util.Scanner;
public class AddTwoNumbers {
   public static void main(String[] args) {
       // Create Scanner object for input
       Scanner scanner = new Scanner(System.in);
       // Prompt and read first number
       System.out.print("Enter first number: ");
       int num1 = scanner.nextInt();
       // Prompt and read second number
       System.out.print("Enter second number: ");
       int num2 = scanner.nextInt();
       // Calculate sum
       int sum = num1 + num2;
       // Display result
       System.out.println("The sum is: " + sum);
       // Close scanner
       scanner.close();
   }
}

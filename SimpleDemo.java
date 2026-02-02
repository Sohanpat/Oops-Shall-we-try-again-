import java.util.Scanner;

/**
 * Simple demonstration matching the example output from the problem statement.
 */
public class SimpleDemo {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Example matching the problem statement
        int value = InputValidator.getValidatedInt(
            1, 
            100, 
            "Please enter a value: ", 
            "Your value is invalid", 
            scanner
        );
        
        System.out.println("The value chosen by the user is " + value);
        
        scanner.close();
    }
}

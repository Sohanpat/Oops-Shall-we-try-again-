import java.util.Scanner;

/**
 * A utility class for validating user input with customizable bounds and messages.
 */
public class InputValidator {
    
    /**
     * Prompts the user for an integer input within specified bounds.
     * Continues to prompt until a valid input is received.
     * 
     * @param lowerBound the minimum acceptable value (inclusive)
     * @param upperBound the maximum acceptable value (inclusive)
     * @param prompt the message displayed when asking for input
     * @param errorMessage the message displayed when input is invalid
     * @param scanner the Scanner object to read input from
     * @return the validated integer input from the user
     */
    public static int getValidatedInt(int lowerBound, int upperBound, 
                                      String prompt, String errorMessage, 
                                      Scanner scanner) {
        int userInput;
        boolean isValid = false;
        
        // Initial prompt
        System.out.print(prompt);
        
        while (!isValid) {
            // Check if the input is an integer
            if (scanner.hasNextInt()) {
                userInput = scanner.nextInt();
                
                // Check if the integer is within bounds
                if (userInput >= lowerBound && userInput <= upperBound) {
                    isValid = true;
                    return userInput;
                } else {
                    // Input is an integer but out of bounds
                    System.out.println(errorMessage);
                    System.out.print(prompt);
                }
            } else {
                // Input is not an integer at all
                scanner.next(); // Clear the invalid input
                System.out.println(errorMessage);
                System.out.print(prompt);
            }
        }
        
        // This line should never be reached, but required for compilation
        return lowerBound;
    }
    
    /**
     * Overloaded version with default error message.
     * 
     * @param lowerBound the minimum acceptable value (inclusive)
     * @param upperBound the maximum acceptable value (inclusive)
     * @param prompt the message displayed when asking for input
     * @param scanner the Scanner object to read input from
     * @return the validated integer input from the user
     */
    public static int getValidatedInt(int lowerBound, int upperBound, 
                                      String prompt, Scanner scanner) {
        String defaultError = "Invalid input. Please enter a value between " + 
                             lowerBound + " and " + upperBound + ".";
        return getValidatedInt(lowerBound, upperBound, prompt, defaultError, scanner);
    }
    
    /**
     * Validates input for a menu choice (1 to maxChoice).
     * 
     * @param maxChoice the maximum menu option number
     * @param scanner the Scanner object to read input from
     * @return the validated menu choice
     */
    public static int getMenuChoice(int maxChoice, Scanner scanner) {
        String prompt = "Enter your choice (1-" + maxChoice + "): ";
        String error = "Invalid choice. Please select a number between 1 and " + maxChoice + ".";
        return getValidatedInt(1, maxChoice, prompt, error, scanner);
    }
    
    /**
     * Validates a percentage input (0 to 100).
     * 
     * @param prompt the message displayed when asking for input
     * @param scanner the Scanner object to read input from
     * @return the validated percentage
     */
    public static int getPercentage(String prompt, Scanner scanner) {
        String error = "Invalid percentage. Please enter a value between 0 and 100.";
        return getValidatedInt(0, 100, prompt, error, scanner);
    }
    
    /**
     * Validates a non-negative integer input.
     * 
     * @param prompt the message displayed when asking for input
     * @param scanner the Scanner object to read input from
     * @return the validated non-negative integer
     */
    public static int getNonNegativeInt(String prompt, Scanner scanner) {
        String error = "Invalid input. Please enter a non-negative integer (0 or greater).";
        return getValidatedInt(0, Integer.MAX_VALUE, prompt, error, scanner);
    }
    
    /**
     * Validates a positive integer input.
     * 
     * @param prompt the message displayed when asking for input
     * @param scanner the Scanner object to read input from
     * @return the validated positive integer
     */
    public static int getPositiveInt(String prompt, Scanner scanner) {
        String error = "Invalid input. Please enter a positive integer (greater than 0).";
        return getValidatedInt(1, Integer.MAX_VALUE, prompt, error, scanner);
    }
}

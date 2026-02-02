import java.util.Scanner;

/**
 * Driver program to test the InputValidator class in various scenarios.
 */
public class InputValidatorDriver {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Input Validator Testing Program ===");
        System.out.println();
        
        // Test 1: Basic bounded input (like the example)
        System.out.println("TEST 1: Enter a number between 1 and 100");
        System.out.println("Try entering: 500, -100, then 45");
        System.out.println("------------------------------------------");
        int value1 = InputValidator.getValidatedInt(
            1, 
            100, 
            "Please enter a value: ", 
            "Your value is invalid", 
            scanner
        );
        System.out.println("The value chosen by the user is " + value1);
        System.out.println();
        
        // Test 2: Menu choice validation
        System.out.println("TEST 2: Menu Choice Validation");
        System.out.println("Try entering: abc, 0, 5, then 2");
        System.out.println("------------------------------------------");
        System.out.println("Main Menu:");
        System.out.println("1. Start Game");
        System.out.println("2. Load Game");
        System.out.println("3. Settings");
        System.out.println("4. Exit");
        int menuChoice = InputValidator.getMenuChoice(4, scanner);
        System.out.println("You selected option " + menuChoice);
        System.out.println();
        
        // Test 3: Percentage validation
        System.out.println("TEST 3: Percentage Validation (0-100)");
        System.out.println("Try entering: 150, -10, then 75");
        System.out.println("------------------------------------------");
        int percentage = InputValidator.getPercentage(
            "Enter your score as a percentage: ", 
            scanner
        );
        System.out.println("You scored " + percentage + "%");
        System.out.println();
        
        // Test 4: Non-negative integer (like time)
        System.out.println("TEST 4: Non-negative Integer (Time in seconds)");
        System.out.println("Try entering: -5, abc, then 120");
        System.out.println("------------------------------------------");
        int time = InputValidator.getNonNegativeInt(
            "Enter time in seconds: ", 
            scanner
        );
        System.out.println("Time set to " + time + " seconds");
        System.out.println();
        
        // Test 5: Positive integer (like age)
        System.out.println("TEST 5: Positive Integer (Age)");
        System.out.println("Try entering: 0, -1, then 25");
        System.out.println("------------------------------------------");
        int age = InputValidator.getPositiveInt(
            "Enter your age: ", 
            scanner
        );
        System.out.println("Your age is " + age);
        System.out.println();
        
        // Test 6: Custom range (temperature in Fahrenheit)
        System.out.println("TEST 6: Custom Range (Temperature -50 to 150°F)");
        System.out.println("Try entering: 200, -100, then 72");
        System.out.println("------------------------------------------");
        int temperature = InputValidator.getValidatedInt(
            -50, 
            150, 
            "Enter temperature in Fahrenheit: ", 
            "Temperature must be between -50 and 150 degrees.", 
            scanner
        );
        System.out.println("Temperature is " + temperature + "°F");
        System.out.println();
        
        // Test 7: Small range (rating 1-5)
        System.out.println("TEST 7: Small Range (Rating 1-5 stars)");
        System.out.println("Try entering: 10, 0, then 4");
        System.out.println("------------------------------------------");
        int rating = InputValidator.getValidatedInt(
            1, 
            5, 
            "Rate our service (1-5 stars): ", 
            "Please enter a rating between 1 and 5.", 
            scanner
        );
        System.out.println("Thank you for your " + rating + "-star rating!");
        System.out.println();
        
        // Test 8: Negative range
        System.out.println("TEST 8: Negative Range (-100 to -1)");
        System.out.println("Try entering: 0, -200, then -50");
        System.out.println("------------------------------------------");
        int negValue = InputValidator.getValidatedInt(
            -100, 
            -1, 
            "Enter a negative number between -100 and -1: ", 
            "Value must be between -100 and -1.", 
            scanner
        );
        System.out.println("You entered: " + negValue);
        System.out.println();
        
        // Test 9: Single valid value (edge case - range of 1)
        System.out.println("TEST 9: Single Valid Value (only 42 is valid)");
        System.out.println("Try entering: 41, 43, then 42");
        System.out.println("------------------------------------------");
        int answer = InputValidator.getValidatedInt(
            42, 
            42, 
            "What is the answer to life, universe, and everything? ", 
            "Wrong! Try again.", 
            scanner
        );
        System.out.println("Correct! The answer is " + answer);
        System.out.println();
        
        // Test 10: Correlation coefficient range
        System.out.println("TEST 10: Simulating Correlation Coefficient (-100 to 100)");
        System.out.println("Note: In reality this would be -1.0 to 1.0, but using integers");
        System.out.println("Try entering: 150, -150, then 85");
        System.out.println("------------------------------------------");
        int correlation = InputValidator.getValidatedInt(
            -100, 
            100, 
            "Enter correlation value (scaled to -100 to 100): ", 
            "Correlation must be between -100 and 100.", 
            scanner
        );
        System.out.println("Correlation value: " + correlation);
        System.out.println();
        
        System.out.println("=== All Tests Complete ===");
        scanner.close();
    }
}

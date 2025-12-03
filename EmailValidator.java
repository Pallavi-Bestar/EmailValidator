import java.util.Scanner;

public class EmailValidator {
    
    // Method to check if email contains '@'
    public static boolean containsAtSymbol(String email) {
        return email.contains("@");
    }
    
    // Method to check if email contains '.'
    public static boolean containsDot(String email) {
        return email.contains(".");
    }
    
    // Method to check if email starts with a digit
    public static boolean startsWithDigit(String email) {
        if (email.length() == 0) {
            return false;
        }
        char firstChar = email.charAt(0);
        return Character.isDigit(firstChar);
    }
    
    // Method to check if email contains spaces
    public static boolean containsSpace(String email) {
        return email.contains(" ");
    }
    
    // Main validation method
    public static boolean isValidEmail(String email) {
        // Check all rules
        boolean hasAt = containsAtSymbol(email);
        boolean hasDot = containsDot(email);
        boolean startsDigit = startsWithDigit(email);
        boolean hasSpace = containsSpace(email);
        
        // Email is valid if it has @ and ., doesn't start with digit, and has no spaces
        return hasAt && hasDot && !startsDigit && !hasSpace;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter email address: ");
        String email = scanner.nextLine();
        
        if (isValidEmail(email)) {
            System.out.println("Valid email");
        } else {
            System.out.println("Invalid email");
        }
        
        scanner.close();
    }
}
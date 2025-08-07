package gitconnection;

import java.util.Scanner;

public class giri {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Password Strength Checker");
        System.out.println("------------------------");
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        
        int strength = calculatePasswordStrength(password);
        String strengthLevel = getStrengthLevel(strength);
        
        System.out.println("\nPassword Analysis:");
        System.out.println("Strength Score: " + strength + "/6");
        System.out.println("Strength Level: " + strengthLevel);
        System.out.println(getFeedback(password));
        
        scanner.close();
    }
    
    public static int calculatePasswordStrength(String password) {
        if (password == null || password.isEmpty()) return 0;
        
        int score = 0;
        
        // Length check
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        
        // Character diversity
        if (hasUpperCase(password)) score++;
        if (hasLowerCase(password)) score++;
        if (hasDigit(password)) score++;
        if (hasSpecialChar(password)) score++;
        
        return score;
    }
    
    public static String getStrengthLevel(int score) {
        switch (score) {
            case 0: case 1: return "Very Weak";
            case 2: return "Weak";
            case 3: return "Moderate";
            case 4: return "Strong";
            case 5: case 6: return "Very Strong";
            default: return "Unknown";
        }
    }
    
    public static String getFeedback(String password) {
        if (password == null || password.isEmpty()) {
            return "Please enter a password";
        }
        
        StringBuilder feedback = new StringBuilder("Suggestions:\n");
        
        if (password.length() < 8) {
            feedback.append("- Password should be at least 8 characters long\n");
        }
        if (!hasUpperCase(password)) {
            feedback.append("- Add at least one uppercase letter\n");
        }
        if (!hasLowerCase(password)) {
            feedback.append("- Add at least one lowercase letter\n");
        }
        if (!hasDigit(password)) {
            feedback.append("- Add at least one number\n");
        }
        if (!hasSpecialChar(password)) {
            feedback.append("- Add at least one special character (!@#$%^&* etc.)\n");
        }
        
        if (feedback.toString().equals("Suggestions:\n")) {
            return "Your password meets all basic security requirements!";
        }
        
        return feedback.toString();
    }
    
    // Helper methods
    private static boolean hasUpperCase(String str) {
        return !str.equals(str.toLowerCase());
    }
    
    private static boolean hasLowerCase(String str) {
        return !str.equals(str.toUpperCase());
    }
    
    private static boolean hasDigit(String str) {
        return str.matches(".*\\d.*");
    }
    
    private static boolean hasSpecialChar(String str) {
        return str.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
    }
}
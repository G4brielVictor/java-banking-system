package Revisao.util.validation;

public class AccountValidator {
    
    public void passwordValidation(String password) {
        if(password == null || password.isBlank() || password.length() < 8 || !password.matches(".*[A-Z].*") || !password.matches(".*[a-z].*") || !password.matches(".*[0-9].*")){
            throw new IllegalArgumentException("Password must be at least 8 characters long and contain at least one uppercase letter, one lowercase letter, and one digit.");
        }
    }
    
}

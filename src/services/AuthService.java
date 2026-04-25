package services;

import models.Account;
import models.Transaction;
import models.Wallet;

import java.util.Scanner;

public class AuthService {
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final int USERNAME_MIN = 3;
    private static final int USERNAME_MAX = 20;
    private static final int PASSWORD_MIN = 8;
    private static final int MINIMUM_AGE = 18;
    private static final String EGYPT_PHONE_REGEX = "^01[0-9]{9}$";
    private final Wallet  wallet;
    private final Scanner scanner;

    public AuthService(Wallet wallet, Scanner scanner) {
        this.wallet = wallet;
        this.scanner = scanner;
    }

    public void register(){
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("        Create Account          ");
        System.out.println("╚══════════════════════════════╝");

        String username    = promptValidUsername();
        String password    = promptValidPassword();
        int age         = promptValidAge();
        String phoneNumber = promptValidPhone();

        Account newAccount = new Account(username, password, phoneNumber, age);
        wallet.addAccount(newAccount);

        newAccount.addTransaction(new Transaction(Transaction.SIGNUP, 0.0, username));

        System.out.println("\n✔ Account created successfully! Welcome, " + username + ".");
    }

    public Account login() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("             Login              ");
        System.out.println("╚══════════════════════════════╝");

        int attempts = 0;

        while (attempts < MAX_LOGIN_ATTEMPTS) {
            int remaining = MAX_LOGIN_ATTEMPTS - attempts;
            System.out.println("Attempts remaining: " + remaining);

            // ── Step 1: get username ──
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();

            if (username.isEmpty()) {
                System.out.println("✘ Username cannot be empty.\n");
                attempts++;
                continue;
            }

            // ── Step 2: check account exists ──
            Account account = wallet.getAccount(username);
            if (account == null) {
                System.out.println("✘ No account found with that username.\n");
                attempts++;
                continue;
            }

            // ── Step 3: check account is active ──
            if (!account.isActive()) {
                System.out.println("✘ This account has been deactivated. Contact support.");
                return null;
            }

            // ── Step 4: get password ──
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("✘ Password cannot be empty.\n");
                attempts++;
                continue;
            }

            // ── Step 5: verify password ──
            if (!account.getPassword().equals(password)) {
                System.out.println("✘ Incorrect password.\n");
                attempts++;
                continue;
            }

            // ── Success ──
            account.addTransaction(new Transaction(Transaction.LOGIN, 0.0, username));
            System.out.println("\n✔ Welcome back, " + username + "!");
            return account;
        }

        // Exhausted all attempts
        System.out.println("\n✘ Too many failed attempts. Please try again later.");
        return null;
    }

    public void changePassword(Account account) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("        Change Password         ");
        System.out.println("╚══════════════════════════════╝");

        // ── Step 1: verify old password ──
        System.out.print("Enter current password: ");
        String oldInput = scanner.nextLine().trim();

        if (!account.getPassword().equals(oldInput)) {
            System.out.println("✘ Incorrect current password. Password not changed.");
            return;
        }

        // ── Step 2: get and validate new password ──
        String newPassword = promptValidPassword();

        // ── Step 3: prevent reuse ──
        if (newPassword.equals(account.getPassword())) {
            System.out.println("✘ New password must be different from your current password.");
            return;
        }

        // ── Step 4: apply ──
        account.setPassword(newPassword);
        System.out.println("✔ Password changed successfully.");
    }

    public void seedAdminAccount() {
        if (!wallet.usernameExists("IAM")) {
            Account admin = new Account("IAM", "IAM123", "01000000000", 30, true);
            wallet.addAccount(admin);
            System.out.println("[System] Admin account (IAM) initialized.");
        }
    }

    private String promptValidUsername() {
        while (true) {
            System.out.print("Username: ");
            String input = scanner.nextLine().trim();

            String error = validateUsername(input);
            if (error != null) {
                System.out.println("✘ " + error);
            } else {
                return input;
            }
        }
    }
    private String validateUsername(String username){
        if(username.isEmpty()) {
            return "Username cannot be empty.";
        }
        if(username.length() < USERNAME_MIN || username.length() > USERNAME_MAX){
            return "Username must be between " + USERNAME_MIN + " and " + USERNAME_MAX + " characters.";
        }
        if(!Character.isUpperCase(username.charAt(0))){
            return "Username must start with an uppercase letter.";
        }
        if(wallet.usernameExists(username)){
            return "Username '" + username + "' is already taken. Please choose another.";
        }
        return null;
    }

    private String promptValidPassword() {
        while (true) {
            System.out.print("Password: ");
            String input = scanner.nextLine().trim();

            String error = validatePassword(input);
            if (error != null) {
                System.out.println("✘ " + error);
            } else {
                return input;
            }
        }
    }
    private String validatePassword(String password){
        if (password.length() < PASSWORD_MIN) {
            return "Password must be at least " + PASSWORD_MIN + " characters.";
        }

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for(char c: password.toCharArray()){
            if(Character.isUpperCase(c))
                hasUpper = true;
            if(Character.isDigit(c))
                hasDigit = true;
            if(!Character.isLetterOrDigit(c))
                hasSpecial = true;
        }
        if (!hasUpper)
            return "Password must contain at least one uppercase letter.";
        if (!hasDigit)
            return "Password must contain at least one digit.";
        if (!hasSpecial)
            return "Password must contain at least one special character (e.g. @, #, !).";

        return null;
    }

    private int promptValidAge() {
        while (true) {
            System.out.print("Age: ");
            String input = scanner.nextLine().trim();

            try {
                int age = Integer.parseInt(input);
                String error = validateAge(age);
                if (error != null) {
                    System.out.println("✘ " + error);
                } else {
                    return age;
                }
            } catch (NumberFormatException e) {
                System.out.println("✘ Age must be a whole number.");
            }
        }
    }
    private String validateAge(int age){
        if (age < MINIMUM_AGE) {
            return "You must be at least " + MINIMUM_AGE + " years old to register.";
        }
        return null;
    }

    private String promptValidPhone() {
        while (true) {
            System.out.print("Phone number: ");
            String input = scanner.nextLine().trim();

            String error = validatePhone(input);
            if (error != null) {
                System.out.println("✘ " + error);
            } else {
                return input;
            }
        }
    }
    private String validatePhone(String phoneNumber){
        if(phoneNumber.isEmpty()){
            return "Phone number cannot be empty.";
        }
        if(!phoneNumber.matches(EGYPT_PHONE_REGEX)){
            return "Phone number must start with 01 and be exactly 11 digits (e.g. 01012345678).";
        }
        if(wallet.phoneExists(phoneNumber)){
            return "This phone number is already registered to another account.";
        }
        return null;
    }

}

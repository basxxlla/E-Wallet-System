package services;

import models.Account;
import models.Transaction;
import models.Wallet;

import java.util.Scanner;

public class AccountService {
    private final Wallet  wallet;
    private final Scanner scanner;

    public AccountService(Wallet wallet, Scanner scanner) {
        this.wallet  = wallet;
        this.scanner = scanner;
    }

    public void deposit(Account account) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("            Deposit             ");
        System.out.println("╚══════════════════════════════╝");
        System.out.printf("Current balance: %.2f EGP%n", account.getBalance());

        double amount = promptPositiveAmount("Amount to deposit");
        if (amount == -1)
            return;

        account.setBalance(account.getBalance() + amount);
        account.addTransaction(new Transaction(Transaction.DEPOSIT, amount, account.getUsername()));

        System.out.printf("%n✔ Deposit successful. New balance: %.2f EGP%n", account.getBalance());
    }

    public void withdraw(Account account) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("           Withdraw             ");
        System.out.println("╚══════════════════════════════╝");
        System.out.printf("Current balance: %.2f EGP%n", account.getBalance());

        double amount = promptPositiveAmount("Amount to withdraw");
        if (amount == -1)
            return;

        if (amount > account.getBalance()) {
            System.out.printf("✘ Insufficient balance. You have %.2f EGP.%n", account.getBalance());
            return;
        }

        account.setBalance(account.getBalance() - amount);
        account.addTransaction(new Transaction(Transaction.WITHDRAW, amount, account.getUsername()));

        System.out.printf("%n✔ Withdrawal successful. New balance: %.2f EGP%n", account.getBalance());
    }

    public void transfer(Account sender) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("           Transfer             ");
        System.out.println("╚══════════════════════════════╝");
        System.out.printf("Current balance: %.2f EGP%n", sender.getBalance());

        // ── Step 1: destination username ──
        System.out.print("Transfer to (username): ");
        String destinationUsername = scanner.nextLine().trim();

        if (destinationUsername.isEmpty()) {
            System.out.println("✘ Destination username cannot be empty.");
            return;
        }

        // ── Step 2: destination must exist ──
        Account receiver = wallet.getAccount(destinationUsername);
        if (receiver == null) {
            System.out.println("✘ No account found with username '" + destinationUsername + "'.");
            return;
        }

        // ── Step 3: cannot transfer to yourself ──
        if (sender.getUsername().equals(receiver.getUsername())) {
            System.out.println("✘ You cannot transfer money to yourself.");
            return;
        }

        // ── Step 4: destination must be active ──
        if (!receiver.isActive()) {
            System.out.println("✘ The destination account is inactive and cannot receive transfers.");
            return;
        }

        // ── Step 5: amount ──
        double amount = promptPositiveAmount("Amount to transfer");
        if (amount == -1) return;

        // ── Step 6: sufficient balance ──
        if (amount > sender.getBalance()) {
            System.out.printf("✘ Insufficient balance. You have %.2f EGP.%n", sender.getBalance());
            return;
        }

        // ── Step 7: execute the transfer ──
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        // Both accounts get a transaction record
        Transaction tx = new Transaction(Transaction.TRANSFER, amount,
                sender.getUsername(), receiver.getUsername());
        sender.addTransaction(tx);
        receiver.addTransaction(tx);

        System.out.println("\n✔ Transfer successful!");
        System.out.printf("  Sent        : %.2f EGP  →  %s%n", amount, receiver.getUsername());
        System.out.printf("  Your balance: %.2f EGP%n", sender.getBalance());
    }

    public void showDetails(Account account) {
        System.out.println("\n" + account.toString());

        var history = account.getTransactions();
        if (history.isEmpty()) {
            System.out.println("No transaction history yet.");
            return;
        }

        System.out.println("Recent transactions (last 5):");
        System.out.println("─".repeat(60));

        // Show only the last 5, most recent first
        int start = Math.max(0, history.size() - 5);
        for (int i = history.size() - 1; i >= start; i--) {
            System.out.println("  " + history.get(i));
        }
        System.out.println("─".repeat(60));
    }

    public boolean deleteAccount(Account account) {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("         Delete Account         ");
        System.out.println("╚══════════════════════════════╝");
        System.out.println("⚠ This action is permanent and cannot be undone.");
        System.out.print("Type your username to confirm deletion: ");

        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equals(account.getUsername())) {
            System.out.println("✘ Username did not match. Account not deleted.");
            return false;
        }

        wallet.removeAccount(account.getUsername());
        System.out.println("✔ Account '" + account.getUsername() + "' has been permanently deleted.");
        return true;
    }

    public boolean toggleActive(Account account) {
        boolean newStatus = !account.isActive();
        account.setActive(newStatus);

        if (newStatus) {
            System.out.println("✔ Your account has been reactivated.");
        } else {
            System.out.println("✔ Your account has been deactivated. You will be logged out.");
        }

        return newStatus;
    }

    private double promptPositiveAmount(String label) {
        int attempts = 0;

        while (attempts < 3) {
            System.out.print(label + ": ");
            String input = scanner.nextLine().trim();

            try {
                double amount = Double.parseDouble(input);

                if (amount <= 0) {
                    System.out.println("✘ Amount must be greater than zero.");
                } else {
                    return amount;
                }

            } catch (NumberFormatException e) {
                System.out.println("✘ Invalid amount. Please enter a number (e.g. 500 or 250.75).");
            }

            attempts++;
        }

        System.out.println("✘ Too many invalid attempts. Returning to menu.");
        return -1;
    }

}

package services;
import models.Account;
import models.Transaction;
import models.Wallet;

import java.util.Scanner;

public class AdminService {
    private final Wallet  wallet;
    private final Scanner scanner;

    public AdminService(Wallet wallet, Scanner scanner) {
        this.wallet  = wallet;
        this.scanner = scanner;
    }

    public void listAllAccounts(Account admin) {
        if (!requireAdmin(admin)) return;

        var accounts = wallet.getAccounts();

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("                    All Accounts                            ");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        if (accounts == null || accounts.isEmpty()) {
            System.out.println("  No accounts found.");
            return;
        }

        System.out.printf("  %-20s %-14s %-10s %-8s%n",
                "Username", "Balance (EGP)", "Status", "Role");
        System.out.println("  " + "─".repeat(56));

        for (Account a : accounts.values()) {
            String status = a.isActive() ? "Active" : "Inactive";
            String role = a.isAdmin() ? "Admin" : "User";

            System.out.printf("  %-20s %-14.2f %-10s %-8s%n",
                    a.getUsername(),
                    a.getBalance(),
                    status,
                    role);
        }

        System.out.println("  " + "─".repeat(56));
        System.out.printf("  Total accounts: %d%n", accounts.size());
    }

    public void viewAllTransactions(Account admin) {
        if (!requireAdmin(admin)) return;

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("                  All Transactions                          ");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        var accounts = wallet.getAccounts();

        if (accounts == null || accounts.isEmpty()) {
            System.out.println("  No accounts found.");
            return;
        }

        for (Account account : accounts.values()) {
            if (account == null) continue;

            var transactions = account.getTransactions();

            int txCount = (transactions == null) ? 0 : transactions.size();

            System.out.println("\n  ▶ " + account.getUsername()
                    + " (" + txCount + " transactions)");
            System.out.println("  " + "─".repeat(56));

            if (transactions == null || transactions.isEmpty()) {
                System.out.println("    No transactions yet.");
                continue;
            }

            for (Transaction tx : transactions) {
                if (tx != null) {
                    System.out.println("    " + tx);
                }
            }
        }
    }

    public void deleteAccount(Account admin) {
        if (!requireAdmin(admin)) return;

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("       Delete Any Account       ");
        System.out.println("╚══════════════════════════════╝");

        System.out.print("Enter username to delete: ");
        String target = scanner.nextLine().trim();

        // ── Cannot delete yourself ──
        if (target.equals(admin.getUsername())) {
            System.out.println("✘ You cannot delete your own admin account.");
            return;
        }

        // ── Account must exist ──
        Account targetAccount = wallet.getAccount(target);
        if (targetAccount == null) {
            System.out.println("✘ No account found with username '" + target + "'.");
            return;
        }

        // ── Confirm ──
        System.out.println("⚠ This will permanently delete '" + target + "'. This cannot be undone.");
        System.out.print("Type the username again to confirm: ");
        String confirmation = scanner.nextLine().trim();

        if (!confirmation.equals(target)) {
            System.out.println("✘ Username did not match. Account not deleted.");
            return;
        }

        wallet.removeAccount(target);
        System.out.println("✔ Account '" + target + "' has been permanently deleted.");
    }

    public void toggleActiveStatus(Account admin) {
        if (!requireAdmin(admin)) return;

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("    Toggle Account Status       ");
        System.out.println("╚══════════════════════════════╝");

        System.out.print("Enter username to toggle: ");
        String target = scanner.nextLine().trim();

        // ── Cannot deactivate yourself ──
        if (target.equals(admin.getUsername())) {
            System.out.println("✘ You cannot deactivate your own admin account.");
            return;
        }

        // ── Account must exist ──
        Account targetAccount = wallet.getAccount(target);
        if (targetAccount == null) {
            System.out.println("✘ No account found with username '" + target + "'.");
            return;
        }

        // ── Toggle ──
        boolean newStatus = !targetAccount.isActive();
        targetAccount.setActive(newStatus);

        String statusLabel = newStatus ? "activated" : "deactivated";
        System.out.println("✔ Account '" + target + "' has been " + statusLabel + ".");
    }


    private boolean requireAdmin(Account account) {
        if (!account.isAdmin()) {
            System.out.println("✘ Access denied. This action requires admin privileges.");
            return false;
        }
        return true;
    }
}

package app;

import models.Account;
import services.AccountService;
import services.AdminService;
import services.AuthService;

import java.util.Scanner;

public class MenuHandler {
    private final AuthService authService;
    private final AccountService accountService;
    private final AdminService adminService;
    private final Scanner scanner;

    public MenuHandler(AuthService authService, AccountService accountService, AdminService   adminService, Scanner scanner) {
        this.authService    = authService;
        this.accountService = accountService;
        this.adminService   = adminService;
        this.scanner        = scanner;
    }

    // ═════════════════════════════════════════════
    //  MAIN MENU  (before login)
    // ═════════════════════════════════════════════

    public void showMainMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("    Welcome to Cat Wallet 💳     ");
        System.out.println("╚══════════════════════════════╝");

        boolean running = true;

        while (running) {
            System.out.println("""

                    ── Main Menu ──────────────────
                    [1] Sign up
                    [2] Login
                    [0] Exit
                    ───────────────────────────────""");

            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> authService.register();

                case "2" -> {
                    Account account = authService.login();

                    if (account != null) {
                        // Route to the correct menu based on role
                        if (account.isAdmin()) {
                            showAdminMenu(account);
                        } else {
                            showUserMenu(account);
                        }
                    }
                }

                case "0" -> {
                    System.out.println("\n👋 Thank you for using Cat Wallet. Goodbye!");
                    running = false;
                }

                default -> System.out.println("✘ Invalid choice. Please enter 1, 2, or 0.");
            }
        }
    }


    private void showUserMenu(Account account) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("""

                    ── User Menu ──────────────────
                    [1] Deposit
                    [2] Withdraw
                    [3] Transfer
                    [4] Account details
                    [5] Change password
                    [6] Deactivate my account
                    [7] Delete my account
                    [0] Logout
                    ───────────────────────────────""");

            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> accountService.deposit(account);

                case "2" -> accountService.withdraw(account);

                case "3" -> accountService.transfer(account);

                case "4" -> accountService.showDetails(account);

                case "5" -> authService.changePassword(account);

                case "6" -> {
                    // toggleActive returns false when account is now inactive
                    boolean isNowActive = accountService.toggleActive(account);
                    if (!isNowActive) {
                        loggedIn = false; // force logout after self-deactivation
                    }
                }

                case "7" -> {
                    // deleteAccount returns true if deletion confirmed
                    boolean deleted = accountService.deleteAccount(account);
                    if (deleted) {
                        loggedIn = false; // force logout — account no longer exists
                    }
                }

                case "0" -> {
                    System.out.println("✔ Logged out. See you next time, " + account.getUsername() + "!");
                    loggedIn = false;
                }

                default -> System.out.println("✘ Invalid choice. Please enter a number from the menu.");
            }
        }
    }

    private void showAdminMenu(Account admin) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("""

                    ── Admin Menu ─────────────────
                    [1] List all accounts
                    [2] View all transactions
                    [3] Delete an account
                    [4] Toggle account status
                    ─── Personal ──────────────────
                    [5] Deposit (own account)
                    [6] My account details
                    [7] Change my password
                    [0] Logout
                    ───────────────────────────────""");

            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> adminService.listAllAccounts(admin);

                case "2" -> adminService.viewAllTransactions(admin);

                case "3" -> adminService.deleteAccount(admin);

                case "4" -> adminService.toggleActiveStatus(admin);

                case "5" -> accountService.deposit(admin);

                case "6" -> accountService.showDetails(admin);

                case "7" -> authService.changePassword(admin);

                case "0" -> {
                    System.out.println("✔ Admin logged out. Goodbye, " + admin.getUsername() + "!");
                    loggedIn = false;
                }

                default -> System.out.println("✘ Invalid choice. Please enter a number from the menu.");
            }
        }
    }

}

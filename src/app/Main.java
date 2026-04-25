package app;

import models.Wallet;
import services.AccountService;
import services.AdminService;
import services.AuthService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ── 1. Shared infrastructure ──────────────────────────────
        Wallet  wallet  = new Wallet();
        Scanner scanner = new Scanner(System.in);

        // ── 2. Services (all share the same Wallet + Scanner) ─────
        AuthService authService    = new AuthService(wallet, scanner);
        AccountService accountService = new AccountService(wallet, scanner);
        AdminService   adminService   = new AdminService(wallet, scanner);

        // ── 3. Seed the built-in admin account (IAM / IAM123) ─────
        authService.seedAdminAccount();

        // ── 4. Hand control to the menu ───────────────────────────
        MenuHandler menuHandler = new MenuHandler(authService, accountService, adminService, scanner);

        menuHandler.showMainMenu();

        // ── 5. Clean up ───────────────────────────────────────────
        scanner.close();
        System.out.println("[System] Application shut down.");
    }
}
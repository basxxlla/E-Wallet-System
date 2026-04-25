package models;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Wallet {
    private Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account){
        accounts.put(account.getUsername(), account);
    }

    public void removeAccount(String username) {
        accounts.remove(username);
    }

    public Account getAccount(String username) {
        return accounts.get(username);
    }

    public Map<String, Account> getAccounts() {
        return accounts;
    }

    public boolean usernameExists(String username) {
        return accounts != null && accounts.containsKey(username);
    }

    public boolean phoneExists(String phoneNumber) {
        return accounts.values()
                .stream()
                .anyMatch(a -> a.getPhoneNumber().equals(phoneNumber));
    }

    public int size() {
        return accounts.size();
    }

    @Override
    public String toString() {
        if (accounts.isEmpty()) {
            return "Wallet is empty.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Wallet (%d accounts):\n".formatted(accounts.size()));
        accounts.values().forEach(a ->
                sb.append("  - %s | Balance: %.2f EGP | Active: %b | Admin: %b\n"
                        .formatted(a.getUsername(), a.getBalance(), a.isActive(), a.isAdmin()))
        );
        return sb.toString();
    }


}

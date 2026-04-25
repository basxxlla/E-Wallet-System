package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    public static final String DEPOSIT  = "DEPOSIT";
    public static final String WITHDRAW = "WITHDRAW";
    public static final String TRANSFER = "TRANSFER";
    public static final String SIGNUP   = "SIGNUP";
    public static final String LOGIN    = "LOGIN";

    private final String type;
    private final double amount;
    private final LocalDateTime timestamp;
    private final String fromUser;
    private final String toUser;

    public Transaction(String type, double amount, String fromUser, String toUser) {
        this.type      = type;
        this.amount    = amount;
        this.timestamp = LocalDateTime.now();
        this.fromUser  = fromUser;
        this.toUser    = toUser;
    }

    public Transaction(String type, double amount, String username) {
        this(type, amount, username, username);
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getFromUser() { return fromUser; }
    public String getToUser() { return toUser; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String time = timestamp.format(fmt);

        return switch (type) {
            case DEPOSIT  -> "[%s]  %-10s  +%.2f EGP".formatted(time, type, amount);
            case WITHDRAW -> "[%s]  %-10s  -%.2f EGP".formatted(time, type, amount);
            case TRANSFER -> {
                // Show direction from the perspective of the account viewing it.
                // fromUser sent money → show as outgoing (-)
                // toUser received money → show as incoming (+)
                if (fromUser.equals(toUser)) {
                    yield "[%s]  %-10s  %.2f EGP".formatted(time, type, amount);
                } else {
                    yield "[%s]  %-10s  -%.2f EGP  →  %s  |  +%.2f EGP  ←  %s"
                            .formatted(time, type, amount, toUser, amount, fromUser);
                }
            }
            case SIGNUP -> "[%s]  %-10s  Account created".formatted(time, type);
            case LOGIN  -> "[%s]  %-10s  Logged in".formatted(time, type);
            default     -> "[%s]  %-10s  %.2f EGP".formatted(time, type, amount);
        };
    }
}

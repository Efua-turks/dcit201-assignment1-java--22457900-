/*
 * Name: [Ewura Efua Besima Turkson]
 * Student ID: [22457900]
 * Question: Q1 - Encapsulation
 */

import java.util.Locale;

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!pin.equals(enteredPin) || !Double.isFinite(amount) || amount <= 0
                || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        if (to == null || to == this || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (!withdraw(amount, enteredPin)) {
            return false;
        }
        if (!to.deposit(amount)) {
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}

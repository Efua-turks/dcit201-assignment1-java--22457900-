/*
 * Name: [Ewura Efua Besima Turkson]
 * Student ID: [22457900]
 * Question: Q1 - Encapsulation - Testing
 */

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Camille = new MoMoWallet("Camille Sinclair", "0241234567", "1234");
        MoMoWallet Isabella = new MoMoWallet("Isabella Monroe", "0559876543", "5678");

        System.out.println("Valid deposit: " + Camille.deposit(4000));
        System.out.println("Invalid deposit: " + Camille.deposit(-100));
        System.out.println("Wrong PIN withdrawal: " + Camille.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + Camille.withdraw(500, "1234"));
        System.out.println("Transfer to Camille: " + Camille.transfer(Isabella, 1000, "1234"));
        System.out.println("Withdrawal larger than balance: " + Camille.withdraw(3000, "1234"));
        System.out.println("Withdrawal breaking daily limit: " + Camille.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + Camille.changePin("1234", "4321"));
        System.out.println("Withdrawal using new PIN: " + Camille.withdraw(100, "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(Camille);
        System.out.println(Isabella);
        System.out.println("Camille transactions: " + Camille.getTransactionCount());
        System.out.println("Isabella transactions: " + Isabella.getTransactionCount());
    }
}

package OOP.Assignment;

public class Wallet extends Payment {
    private String walletId;

    public Wallet(String walletId) {
        this.walletId = walletId;
    }

    @Override
    void processPayment(double amount) {
        System.out.println("Processing Wallet payment of $" + amount);

    }
}

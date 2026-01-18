package OOP.Assignment;

public class Card extends Payment {
    private String cardNumber;


    public Card(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    @Override
    void processPayment(double amount) {
        System.out.println("Processing card payment of $" + amount);

    }
}

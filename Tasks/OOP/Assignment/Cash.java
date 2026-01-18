package OOP.Assignment;

public class Cash extends Payment {

    @Override
    void processPayment(double amount) {
        System.out.println("Processing cash payment of $" + amount);
        System.out.println("please hand the cash to the cashier");
    }
}

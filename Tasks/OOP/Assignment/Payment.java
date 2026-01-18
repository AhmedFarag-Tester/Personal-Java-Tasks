package OOP.Assignment;

abstract class Payment {
    private double balance;


    abstract void processPayment(double amount);

    public void primtReceipt(double amount) {
        System.out.println("Payment of $" + amount);
    }


}


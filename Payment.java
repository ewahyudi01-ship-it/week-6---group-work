public class Payment {

    double currency;

    public Payment(double currency) {
        this.currency = currency;
    }

    public void pay() {
        System.out.println("You pay $" + currency);
    }
}

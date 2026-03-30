public class CreditCard extends Payment{

    public CreditCard(double currency) {
        super(currency);
    }

    @Override
    public void pay() {
        System.out.println("Acccount C,You pay $" + currency);
    }
}

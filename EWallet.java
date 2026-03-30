public class EWallet extends Payment{

    public EWallet(double currency) {
        super(currency);
    }

    @Override
    public void pay() {
        System.out.println("Acccount D,You pay $" + currency);
    }
}

public class BankTransfer extends Payment{

    public BankTransfer(double currency) {
        super(currency);
    }

    @Override
    public void pay() {
        System.out.println("Acccount E, You pay $" + currency);
    }
}

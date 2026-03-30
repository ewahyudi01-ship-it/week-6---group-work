//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Payment p = new Payment(0);

        p = new CreditCard(35.0);
        p.pay();

        Payment p1 = new EWallet(65.0);
        p1.pay();

        Payment p2 = new BankTransfer(75.0);
        p2.pay();


    }
}
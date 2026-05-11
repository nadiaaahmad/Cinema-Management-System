public class WalletPayment implements Payment {
    @Override
    public void makePayment() {
        System.out.println("Payment made using Wallet.");
    }
}
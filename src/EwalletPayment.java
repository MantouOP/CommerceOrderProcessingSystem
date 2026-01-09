public class EwalletPayment extends Payment {
    private String walletId;

    public EwalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    @Override
    public void processPayment() {
        System.out.println("📱 Processing e-wallet payment of RM " + amount);
        System.out.println("Wallet ID: " + walletId);
        System.out.println("✔ Payment Successful");
    }
}

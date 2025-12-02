public class EWalletPayment extends Payment {
    private double balance;

    public EWalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Thanh toán bằng ví điện tử thành công!");
            return true;
        } else {
            System.out.println("Số dư ví không đủ!");
            return false;
        }
    }

    public double getBalance() {
        return balance;
    }
}

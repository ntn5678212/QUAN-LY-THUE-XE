public class CardPayment extends Payment {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Thanh toán bằng thẻ " + cardNumber + " thành công!");
        return true; 
    }
}


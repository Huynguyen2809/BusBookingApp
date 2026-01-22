package factory;

public class BankPayment implements PaymentMethod {
    @Override
    public String processPayment(double amount) {
        return "Thanh toán bằng Ngân hàng: " + amount + " VND";
    }
}
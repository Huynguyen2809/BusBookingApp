package factory;

public class CashPayment implements PaymentMethod {
    @Override
    public String processPayment(double amount) {
        return "Tiền mặt: " + amount + " VND";
    }
}
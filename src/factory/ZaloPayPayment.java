package factory;

public class ZaloPayPayment implements PaymentMethod {
    @Override
    public String processPayment(double amount) {
        return "Zalopay: " + amount + " VND";
    }
}
package factory;

public class VNPayPayment implements PaymentMethod {
    @Override
    public String processPayment(double amount) {
        return "Vnpay: " + amount + " VND";
    }
}
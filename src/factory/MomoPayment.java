package factory;

public class MomoPayment implements PaymentMethod {
    @Override
    public String processPayment(double amount) {
        return "Momo: " + amount + " VND";
    }
}

package factory;

public class PaymentFactory {
    public static PaymentMethod createPaymentMethod(String type) {
        switch (type) {
            case "Momo": return new MomoPayment();
            case "Zalopay": return new ZaloPayPayment();
            case "Vnpay": return new VNPayPayment();
            case "Bank": return new BankPayment();
            case "Cash": return new CashPayment();
            default: throw new IllegalArgumentException("Phương thức thanh toán không hợp lệ!");
        }
    }
}
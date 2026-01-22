package decorator;

public class BaseTicketPrice implements TicketPrice {
    private double basePrice;

    public BaseTicketPrice(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return "Không có giảm giá";
    }
}
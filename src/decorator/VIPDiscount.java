package decorator;

public class VIPDiscount extends DiscountDecorator {
    public VIPDiscount(TicketPrice ticketPrice) {
        super(ticketPrice);
    }

    @Override
    public double getPrice() {
        return ticketPrice.getPrice() * 0.70; // Giảm 30%
    }

    @Override
    public String getDescription() {
        return "khachhangvip (30%)";
    }
}
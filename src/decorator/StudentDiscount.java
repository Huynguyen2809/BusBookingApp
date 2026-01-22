package decorator;

public class StudentDiscount extends DiscountDecorator {
    public StudentDiscount(TicketPrice ticketPrice) {
        super(ticketPrice);
    }

    @Override
    public double getPrice() {
        return ticketPrice.getPrice() * 0.80; // Giảm 20%
    }

    @Override
    public String getDescription() {
        return "toilasinhvien (20%)";
    }
}
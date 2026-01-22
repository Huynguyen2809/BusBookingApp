package decorator;

public abstract class DiscountDecorator implements TicketPrice {
    protected TicketPrice ticketPrice;

    public DiscountDecorator(TicketPrice ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
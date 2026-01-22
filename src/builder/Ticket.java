package builder;

public class Ticket {
    private String name;
    private String phone;
    private String departure;
    private String destination;
    private String date;
    private String time;
    private String busType;
    private int quantity;
    private double price;
    private String paymentMethod;
    private String discountCode;

    private Ticket(TicketBuilder builder) {
        this.name = builder.name;
        this.phone = builder.phone;
        this.departure = builder.departure;
        this.destination = builder.destination;
        this.date = builder.date;
        this.time = builder.time;
        this.busType = builder.busType;
        this.quantity = builder.quantity;
        this.price = builder.price;
        this.paymentMethod = builder.paymentMethod;
        this.discountCode = builder.discountCode;
    }

    public String getInfo() {
        return String.format("----------------------------Vé----------------------------\n" +
                "  Họ và tên: %s\n" +
                "  SĐT: %s\n" +
                "  Điểm đi: %s\n" +
                "  Điểm đến: %s\n" +
                "  Ngày: %s\n" +
                "  Giờ: %s\n" +
                "  Loại xe: %s\n" +
                "  Số lượng: %d\n" +
                "  Thanh toán: %s\n" +
                "  Mã giảm giá: %s\n" +
                "  Thành tiền: %.0f VND\n" +
                "------------------------------------------------------------\n",
                name, phone, departure, destination, date, time, busType, quantity, paymentMethod, discountCode, price);
    }

    public static class TicketBuilder {
        private String name;
        private String phone;
        private String departure;
        private String destination;
        private String date;
        private String time;
        private String busType;
        private int quantity;
        private double price;
        private String paymentMethod;
        private String discountCode;

        public TicketBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public TicketBuilder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public TicketBuilder setDeparture(String departure) {
            this.departure = departure;
            return this;
        }

        public TicketBuilder setDestination(String destination) {
            this.destination = destination;
            return this;
        }

        public TicketBuilder setDate(String date) {
            this.date = date;
            return this;
        }

        public TicketBuilder setTime(String time) {
            this.time = time;
            return this;
        }

        public TicketBuilder setBusType(String busType) {
            this.busType = busType;
            return this;
        }

        public TicketBuilder setQuantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public TicketBuilder setPrice(double price) {
            this.price = price;
            return this;
        }

        public TicketBuilder setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public TicketBuilder setDiscountCode(String discountCode) {
            this.discountCode = discountCode;
            return this;
        }

        public Ticket build() {
            return new Ticket(this);
        }
    }
}
package model;

public enum PaymentType {
    MOMO("Momo"),
    ZALOPAY("Zalopay"),
    VNPAY("Vnpay"),
    BANK("Ngân hàng"),
    CASH("Tiền mặt");

    private final String displayName;

    PaymentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static PaymentType fromString(String text) {
        for (PaymentType b : PaymentType.values()) {
            if (b.displayName.equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}

package model;

public enum BusType {
    GHE_NGOI("Ghế ngồi"),
    GIUONG_NAM("Giường nằm"),
    LIMOUSINE("Limousine");

    private final String displayName;

    BusType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static BusType fromString(String text) {
        for (BusType b : BusType.values()) {
            if (b.displayName.equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}

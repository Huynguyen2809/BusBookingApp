package model;

import java.util.Arrays;

public class Trip {
    private String busNumber;
    private String busType;
    private int availableSeats;
    private String departure;
    private String destination;
    private int price;
    private String[] times;

    public Trip(String busNumber, String busType, int availableSeats, String departure, String destination, int price,
            String... times) {
        this.busNumber = busNumber;
        this.busType = busType;
        this.availableSeats = availableSeats;
        this.departure = departure;
        this.destination = destination;
        this.price = price;
        this.times = times;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public String getBusType() {
        return busType;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public String getDeparture() {
        return departure;
    }

    public String getDestination() {
        return destination;
    }

    public int getPrice() {
        return price;
    }

    public String[] getTimes() {
        return times;
    }
}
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

    public Trip() {
    }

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

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getBusType() {
        return busType;
    }

    public void setBusType(String busType) {
        this.busType = busType;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String[] getTimes() {
        return times;
    }

    public void setTimes(String[] times) {
        this.times = times;
    }
}
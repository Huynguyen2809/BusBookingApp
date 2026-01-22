package state;

import App.BusBookingApp;

public interface BookingState {
    void searchTrip(BusBookingApp app);
    void processPayment(BusBookingApp app);
}
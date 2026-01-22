package state;

import App.BusBookingApp;

public class TripSelectedState implements BookingState {
    @Override
    public void searchTrip(BusBookingApp app) {
        app.searchTrip();
    }

    @Override
    public void processPayment(BusBookingApp app) {
        app.processPayment();
        app.setState(new PaymentCompletedState());
    }
}
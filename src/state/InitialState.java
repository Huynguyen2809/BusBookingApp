package state;

import App.BusBookingApp;
import javax.swing.*;

public class InitialState implements BookingState {
    @Override
    public void searchTrip(BusBookingApp app) {
        app.searchTrip();
        app.setState(new TripSelectedState());
    }

    @Override
    public void processPayment(BusBookingApp app) {
        JOptionPane.showMessageDialog(app, "Vui lòng tìm chuyến xe trước khi thanh toán!");
    }
}
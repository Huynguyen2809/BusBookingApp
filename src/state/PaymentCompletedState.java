package state;

import App.BusBookingApp;
import javax.swing.*;

public class PaymentCompletedState implements BookingState {
    @Override
    public void searchTrip(BusBookingApp app) {
        JOptionPane.showMessageDialog(app, "Vé đã được thanh toán, vui lòng làm mới để đặt vé mới!");
    }

    @Override
    public void processPayment(BusBookingApp app) {
        JOptionPane.showMessageDialog(app, "Vé đã được thanh toán!");
    }
}
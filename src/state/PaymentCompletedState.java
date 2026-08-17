package state;

import controller.BookingController;

public class PaymentCompletedState implements BookingState {
    @Override
    public void searchTrip(BookingController controller) {
        // Do nothing or show message
    }

    @Override
    public void processPayment(BookingController controller) {
        // Do nothing or show message
    }
}
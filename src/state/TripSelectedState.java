package state;

import controller.BookingController;

public class TripSelectedState implements BookingState {
    @Override
    public void searchTrip(BookingController controller) {
        controller.doSearchTrip();
    }

    @Override
    public void processPayment(BookingController controller) {
        controller.doProcessPayment();
        controller.setState(new PaymentCompletedState());
    }
}
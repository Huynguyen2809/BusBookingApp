package state;

import controller.BookingController;

public interface BookingState {
    void searchTrip(BookingController controller);
    void processPayment(BookingController controller);
}
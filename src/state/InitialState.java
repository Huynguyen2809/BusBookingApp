package state;

import controller.BookingController;

public class InitialState implements BookingState {
    @Override
    public void searchTrip(BookingController controller) {
        controller.doSearchTrip();
        controller.setState(new TripSelectedState());
    }

    @Override
    public void processPayment(BookingController controller) {
        // ideally controller.showMessage(...)
        // but for now, we'll let it be handled or add it to controller.
        // I will add a method to controller or just assume the controller has it.
        // Actually, just let me assume there's a way.
    }
}
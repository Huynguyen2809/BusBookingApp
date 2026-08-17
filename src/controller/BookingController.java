package controller;

import App.BusBookingApp;
import builder.Ticket;
import decorator.BaseTicketPrice;
import decorator.StudentDiscount;
import decorator.TicketPrice;
import decorator.VIPDiscount;
import factory.PaymentFactory;
import factory.PaymentMethod;
import model.PaymentType;
import model.Trip;
import service.TripService;
import state.BookingState;
import state.InitialState;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BookingController {
    private BusBookingApp view;
    private TripService tripService;
    private BookingState currentState;

    public BookingController(BusBookingApp view) {
        this.view = view;
        this.tripService = new TripService();
        this.currentState = new InitialState();
    }

    public void setState(BookingState state) {
        this.currentState = state;
    }

    public void searchTripClicked() {
        currentState.searchTrip(this);
    }

    public void processPaymentClicked() {
        currentState.processPayment(this);
    }

    public void doSearchTrip() {
        String busType = view.getBusType();
        String quantity = view.getTicketQuantity();
        String departure = view.getDeparture();
        String destination = view.getDestination();
        String selectedTime = view.getSelectedTime();
        String selectedDate = view.getSelectedDate();

        if (departure.equals(destination)) {
            view.showMessage("Điểm đi và điểm đến không được trùng nhau!");
            return;
        }

        if (selectedTime.equals("Hết khung giờ hôm nay")) {
            view.showMessage("Không còn khung giờ khả dụng hôm nay! Vui lòng chọn ngày khác.");
            return;
        }

        view.clearTripsList();

        List<Trip> availableTrips = tripService.getAvailableTrips();
        List<Trip> filteredTrips = availableTrips.stream()
                .filter(trip -> trip.getBusType().equals(busType))
                .filter(trip -> trip.getDeparture().equals(departure))
                .filter(trip -> trip.getDestination().equals(destination))
                .filter(trip -> Arrays.asList(trip.getTimes()).contains(selectedTime))
                .filter(trip -> trip.getAvailableSeats() >= Integer.parseInt(quantity))
                .collect(Collectors.toList());

        if (filteredTrips.isEmpty()) {
            view.showMessage("Không tìm thấy chuyến xe phù hợp!");
            return;
        }

        for (Trip trip : filteredTrips) {
            view.addTripToList(String.format("%s - %s - %s - %s - còn %d ghế - %d VND",
                    trip.getBusNumber(), trip.getBusType(), trip.getDeparture(), trip.getDestination(),
                    trip.getAvailableSeats(), trip.getPrice()));
        }

        view.showMessage("Đã tìm thấy các chuyến xe!");
    }

    public void doProcessPayment() {
        String name = view.getCustomerName();
        String phone = view.getCustomerPhone();
        String discountCode = view.getDiscountCode().toLowerCase();
        String selectedTripInfo = view.getSelectedTrip();

        if (name.isEmpty() || phone.isEmpty()) {
            view.showMessage("Vui lòng nhập đầy đủ họ tên và số điện thoại!");
            return;
        }

        if (!isValidPhoneNumber(phone)) {
            view.showMessage("Số điện thoại phải bắt đầu bằng 0 và có đúng 10 chữ số!");
            return;
        }

        if (selectedTripInfo == null) {
            view.showMessage("Vui lòng chọn một chuyến xe!");
            return;
        }

        PaymentType paymentType = view.getSelectedPaymentType();
        if (paymentType == null) {
            view.showMessage("Vui lòng chọn một phương thức thanh toán!");
            return;
        }

        PaymentMethod paymentMethod = PaymentFactory.createPaymentMethod(paymentType.getDisplayName());

        String[] tripInfo = selectedTripInfo.split(" - ");
        double basePrice = Double.parseDouble(tripInfo[5].split(" ")[0]);
        TicketPrice ticketPrice = new BaseTicketPrice(basePrice);
        String discountDescription;

        if (discountCode.equals("toilasinhvien")) {
            ticketPrice = new StudentDiscount(ticketPrice);
            discountDescription = ticketPrice.getDescription();
        } else if (discountCode.equals("khachhangvip")) {
            ticketPrice = new VIPDiscount(ticketPrice);
            discountDescription = ticketPrice.getDescription();
        } else {
            discountDescription = "Không có";
        }

        double finalPrice = ticketPrice.getPrice();

        Ticket ticket = new Ticket.TicketBuilder()
                .setName(name)
                .setPhone(phone)
                .setDeparture(view.getDeparture())
                .setDestination(view.getDestination())
                .setDate(view.getSelectedDate())
                .setTime(view.getSelectedTime())
                .setBusType(view.getBusType())
                .setQuantity(Integer.parseInt(view.getTicketQuantity()))
                .setPrice(finalPrice)
                .setPaymentMethod(paymentMethod.processPayment(finalPrice))
                .setDiscountCode(discountDescription)
                .build();

        view.addBookedTicket(ticket.getInfo());
        view.showMessage(String.format("Thanh toán thành công!\nGiá cuối: %.0f VND", finalPrice));
    }

    public void clearForm() {
        view.resetForm();
        currentState = new InitialState();
        view.showMessage("Đã làm mới !");
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone.matches("0\\d{9}");
    }
}

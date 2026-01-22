package App;

import builder.Ticket;
import decorator.BaseTicketPrice;
import decorator.StudentDiscount;
import decorator.TicketPrice;
import decorator.VIPDiscount;
import factory.PaymentFactory;
import factory.PaymentMethod;
import model.Trip;
import state.BookingState;
import state.InitialState;
import state.TripSelectedState;
import state.PaymentCompletedState;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BusBookingApp extends JFrame {
    private JTextField nameField, phoneField, discountCodeField;
    private JComboBox<String> departureCombo, destinationCombo, dateCombo, timeCombo, busTypeCombo, ticketQuantityCombo;
    private JRadioButton momoRadio, zaloRadio, vnPayRadio, bankRadio, cashRadio;
    private JButton searchButton, payButton, clearButton;
    private JList<String> tripList;
    private DefaultListModel<String> tripListModel;
    private JTextArea bookedTicketsArea;
    private BookingState currentState;
    private List<Trip> availableTrips; // Danh sách các chuyến xe mặc định

    public BusBookingApp() {
        currentState = new InitialState();
        setTitle("Bus Booking App");
        setSize(1150, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLocation(100, 100);
        setLayout(new BorderLayout(10, 10));

        // Khởi tạo danh sách chuyến xe mặc định
        initializeTrips();

        Font largeFont = new Font("Arial", Font.PLAIN, 16);

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel titleLabel = new JLabel("BusBooking");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel bookingTitle = new JLabel("Thông tin đặt vé");
        bookingTitle.setFont(new Font("Arial", Font.BOLD, 20));
        inputPanel.add(bookingTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel nameLabel = new JLabel("Họ và tên");
        nameLabel.setFont(largeFont);
        inputPanel.add(nameLabel, gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        nameField.setFont(largeFont);
        nameField.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(nameField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel phoneLabel = new JLabel("Số điện thoại");
        phoneLabel.setFont(largeFont);
        inputPanel.add(phoneLabel, gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        phoneField.setFont(largeFont);
        phoneField.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(phoneField, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        JLabel departureLabel = new JLabel("Điểm đi");
        departureLabel.setFont(largeFont);
        inputPanel.add(departureLabel, gbc);
        gbc.gridx = 1;
        String[] departures = { "Bến xe Miền Đông", "Bến xe Miền Tây", "Bến xe An Sương" };
        departureCombo = new JComboBox<>(departures);
        departureCombo.setFont(largeFont);
        departureCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(departureCombo, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        JLabel destinationLabel = new JLabel("Điểm đến");
        destinationLabel.setFont(largeFont);
        inputPanel.add(destinationLabel, gbc);
        gbc.gridx = 1;
        String[] destinations = { "Dinh Độc Lập", "Phố đi bộ Nguyễn Huệ", "Địa đạo Củ Chi", "Khu du lịch Thủy Châu",
                "Làng hoa Sa Đéc", "Vườn quốc gia Nam Cát Tiên" };
        destinationCombo = new JComboBox<>(destinations);
        destinationCombo.setFont(largeFont);
        destinationCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(destinationCombo, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        JLabel dateLabel = new JLabel("Ngày đi");
        dateLabel.setFont(largeFont);
        inputPanel.add(dateLabel, gbc);
        gbc.gridx = 1;
        String[] dates = getAvailableDates();
        dateCombo = new JComboBox<>(dates);
        dateCombo.setFont(largeFont);
        dateCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(dateCombo, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        JLabel timeLabel = new JLabel("Khung giờ");
        timeLabel.setFont(largeFont);
        inputPanel.add(timeLabel, gbc);
        gbc.gridx = 1;
        String[] times = getAvailableTimes((String) dateCombo.getSelectedItem());
        timeCombo = new JComboBox<>(times);
        timeCombo.setFont(largeFont);
        timeCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(timeCombo, gbc);

        dateCombo.addActionListener(e -> {
            timeCombo.removeAllItems();
            for (String time : getAvailableTimes((String) dateCombo.getSelectedItem())) {
                timeCombo.addItem(time);
            }
        });

        gbc.gridy = 7;
        gbc.gridx = 0;
        JLabel busTypeLabel = new JLabel("Loại xe");
        busTypeLabel.setFont(largeFont);
        inputPanel.add(busTypeLabel, gbc);
        gbc.gridx = 1;
        String[] busTypes = { "Ghế ngồi", "Giường nằm", "Limousine" };
        busTypeCombo = new JComboBox<>(busTypes);
        busTypeCombo.setFont(largeFont);
        busTypeCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(busTypeCombo, gbc);

        gbc.gridy = 8;
        gbc.gridx = 0;
        JLabel quantityLabel = new JLabel("Số lượng vé");
        quantityLabel.setFont(largeFont);
        inputPanel.add(quantityLabel, gbc);
        gbc.gridx = 1;
        String[] quantities = { "1", "2", "3", "4", "5" };
        ticketQuantityCombo = new JComboBox<>(quantities);
        ticketQuantityCombo.setFont(largeFont);
        ticketQuantityCombo.setPreferredSize(new Dimension(200, 30));
        inputPanel.add(ticketQuantityCombo, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        searchButton = new JButton("Tìm chuyến xe");
        searchButton.setFont(largeFont);
        searchButton.addActionListener(e -> currentState.searchTrip(this));
        buttonPanel.add(searchButton);

        clearButton = new JButton("Làm mới");
        clearButton.setFont(largeFont);
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);

        gbc.gridy = 9;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        JPanel middlePanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbcMiddle = new GridBagConstraints();
        gbcMiddle.insets = new Insets(5, 10, 5, 10);
        gbcMiddle.fill = GridBagConstraints.BOTH;

        JPanel tripPanel = new JPanel(new BorderLayout());
        tripPanel.setBorder(BorderFactory.createTitledBorder("Thông tin chuyến xe"));
        tripListModel = new DefaultListModel<>();
        tripList = new JList<>(tripListModel);
        tripList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tripList.setFont(new Font("Arial", Font.PLAIN, 14));
        tripPanel.add(new JScrollPane(tripList), BorderLayout.CENTER);
        gbcMiddle.gridx = 0;
        gbcMiddle.gridy = 0;
        gbcMiddle.weighty = 0.4;
        middlePanel.add(tripPanel, gbcMiddle);

        JPanel paymentPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbcPayment = new GridBagConstraints();
        gbcPayment.insets = new Insets(5, 10, 5, 10);
        gbcPayment.anchor = GridBagConstraints.WEST;

        ButtonGroup paymentGroup = new ButtonGroup();
        momoRadio = new JRadioButton("Momo");
        momoRadio.setFont(largeFont);
        zaloRadio = new JRadioButton("Zalopay");
        zaloRadio.setFont(largeFont);
        vnPayRadio = new JRadioButton("Vnpay");
        vnPayRadio.setFont(largeFont);
        bankRadio = new JRadioButton("Ngân hàng");
        bankRadio.setFont(largeFont);
        cashRadio = new JRadioButton("Tiền mặt");
        cashRadio.setFont(largeFont);
        paymentGroup.add(momoRadio);
        paymentGroup.add(zaloRadio);
        paymentGroup.add(vnPayRadio);
        paymentGroup.add(bankRadio);
        paymentGroup.add(cashRadio);

        gbcPayment.gridx = 0;
        gbcPayment.gridy = 0;
        paymentPanel.add(momoRadio, gbcPayment);
        gbcPayment.gridy = 1;
        paymentPanel.add(zaloRadio, gbcPayment);
        gbcPayment.gridy = 2;
        paymentPanel.add(vnPayRadio, gbcPayment);
        gbcPayment.gridy = 3;
        paymentPanel.add(bankRadio, gbcPayment);
        gbcPayment.gridy = 4;
        paymentPanel.add(cashRadio, gbcPayment);

        JPanel discountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        JLabel discountLabel = new JLabel("Mã giảm giá");
        discountLabel.setFont(largeFont);
        discountPanel.add(discountLabel);
        discountCodeField = new JTextField(15);
        discountCodeField.setFont(largeFont);
        discountCodeField.setPreferredSize(new Dimension(200, 30));
        discountPanel.add(discountCodeField);

        gbcPayment.gridy = 5;
        gbcPayment.gridwidth = 2;
        paymentPanel.add(discountPanel, gbcPayment);

        gbcPayment.gridy = 6;
        payButton = new JButton("Thanh toán");
        payButton.setFont(largeFont);
        payButton.addActionListener(e -> currentState.processPayment(this));
        paymentPanel.add(payButton, gbcPayment);

        gbcMiddle.gridx = 0;
        gbcMiddle.gridy = 1;
        gbcMiddle.weighty = 0.6;
        middlePanel.add(paymentPanel, gbcMiddle);

        JPanel bookedTicketsPanel = new JPanel(new BorderLayout());
        bookedTicketsPanel.setBorder(BorderFactory.createTitledBorder("Danh sách vé đã đặt"));
        bookedTicketsArea = new JTextArea(10, 20);
        bookedTicketsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        bookedTicketsArea.setEditable(false);
        bookedTicketsPanel.add(new JScrollPane(bookedTicketsArea), BorderLayout.CENTER);

        mainPanel.add(inputPanel);
        mainPanel.add(middlePanel);
        mainPanel.add(bookedTicketsPanel);

        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void initializeTrips() {
        availableTrips = new ArrayList<>();
        // Dữ liệu mặc định cho các chuyến xe
        availableTrips.add(new Trip("Xe 01", "Ghế ngồi", 20, "Bến xe Miền Đông", "Địa đạo Củ Chi", 200000, "06:00",
                "08:00", "10:00"));
        availableTrips.add(new Trip("Xe 02", "Ghế ngồi", 15, "Bến xe Miền Đông", "Phố đi bộ Nguyễn Huệ", 180000,
                "08:00", "12:00", "16:00"));
        availableTrips.add(new Trip("Xe 03", "Giường nằm", 10, "Bến xe Miền Tây", "Làng hoa Sa Đéc", 300000, "06:00",
                "14:00", "18:00"));
        availableTrips.add(new Trip("Xe 04", "Giường nằm", 12, "Bến xe Miền Tây", "Vườn quốc gia Nam Cát Tiên", 350000,
                "10:00", "16:00", "22:00"));
        availableTrips.add(new Trip("Xe 05", "Limousine", 8, "Bến xe An Sương", "Khu du lịch Thủy Châu", 400000,
                "08:00", "12:00", "18:00"));
        availableTrips.add(new Trip("Xe 06", "Limousine", 6, "Bến xe An Sương", "Dinh Độc Lập", 380000, "06:00",
                "14:00", "22:00"));
    }

    public void setState(BookingState state) {
        this.currentState = state;
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone.matches("0\\d{9}");
    }

    private String[] getAvailableDates() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String[] dates = new String[7];
        for (int i = 0; i < 7; i++) {
            dates[i] = today.plusDays(i).format(formatter);
        }
        return dates;
    }

    private String[] getAvailableTimes(String selectedDate) {
        String[] allTimes = { "06:00", "08:00", "10:00", "12:00", "14:00", "16:00", "18:00", "22:00" };
        LocalDate today = LocalDate.now();
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        if (selectedDate.equals(today.format(dateFormatter))) {
            List<String> availableTimes = new ArrayList<>();
            for (String time : allTimes) {
                LocalTime tripTime = LocalTime.parse(time, timeFormatter);
                if (!tripTime.isBefore(currentTime)) {
                    availableTimes.add(time);
                }
            }
            if (availableTimes.isEmpty()) {
                return new String[] { "Hết khung giờ hôm nay" };
            }
            return availableTimes.toArray(new String[0]);
        }
        return allTimes;
    }

    public void searchTrip() {
        String busType = (String) busTypeCombo.getSelectedItem();
        String quantity = (String) ticketQuantityCombo.getSelectedItem();
        String departure = (String) departureCombo.getSelectedItem();
        String destination = (String) destinationCombo.getSelectedItem();
        String selectedTime = (String) timeCombo.getSelectedItem();
        String selectedDate = (String) dateCombo.getSelectedItem();

        if (departure.equals(destination)) {
            JOptionPane.showMessageDialog(this, "Điểm đi và điểm đến không được trùng nhau!");
            return;
        }

        if (selectedTime.equals("Hết khung giờ hôm nay")) {
            JOptionPane.showMessageDialog(this, "Không còn khung giờ khả dụng hôm nay! Vui lòng chọn ngày khác.");
            return;
        }

        tripListModel.clear();

        // Lọc danh sách chuyến xe dựa trên tiêu chí
        List<Trip> filteredTrips = availableTrips.stream()
                .filter(trip -> trip.getBusType().equals(busType))
                .filter(trip -> trip.getDeparture().equals(departure))
                .filter(trip -> trip.getDestination().equals(destination))
                .filter(trip -> Arrays.asList(trip.getTimes()).contains(selectedTime))
                .filter(trip -> trip.getAvailableSeats() >= Integer.parseInt(quantity))
                .collect(Collectors.toList());

        if (filteredTrips.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy chuyến xe phù hợp!");
            return;
        }

        for (Trip trip : filteredTrips) {
            tripListModel.addElement(String.format("%s - %s - %s - %s - còn %d ghế - %d VND",
                    trip.getBusNumber(), trip.getBusType(), trip.getDeparture(), trip.getDestination(),
                    trip.getAvailableSeats(), trip.getPrice()));
        }

        JOptionPane.showMessageDialog(this, "Đã tìm thấy các chuyến xe!");
    }

    public void processPayment() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String discountCode = discountCodeField.getText().trim().toLowerCase();
        String selectedTrip = tripList.getSelectedValue();

        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ họ tên và số điện thoại!");
            return;
        }

        if (!isValidPhoneNumber(phone)) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải bắt đầu bằng 0 và có đúng 10 chữ số!");
            return;
        }

        if (selectedTrip == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một chuyến xe!");
            return;
        }

        String paymentType = momoRadio.isSelected() ? "Momo"
                : zaloRadio.isSelected() ? "Zalopay"
                        : vnPayRadio.isSelected() ? "Vnpay"
                                : bankRadio.isSelected() ? "Bank" : cashRadio.isSelected() ? "Cash" : null;
        if (paymentType == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phương thức thanh toán!");
            return;
        }

        PaymentMethod paymentMethod = PaymentFactory.createPaymentMethod(paymentType);

        String[] tripInfo = selectedTrip.split(" - ");
        double basePrice = Double.parseDouble(tripInfo[5].split(" ")[0]); // Lấy giá từ danh sách hiển thị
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
                .setDeparture((String) departureCombo.getSelectedItem())
                .setDestination((String) destinationCombo.getSelectedItem())
                .setDate((String) dateCombo.getSelectedItem())
                .setTime((String) timeCombo.getSelectedItem())
                .setBusType((String) busTypeCombo.getSelectedItem())
                .setQuantity(Integer.parseInt((String) ticketQuantityCombo.getSelectedItem()))
                .setPrice(finalPrice)
                .setPaymentMethod(paymentMethod.processPayment(finalPrice))
                .setDiscountCode(discountDescription)
                .build();

        bookedTicketsArea.append(ticket.getInfo());
        JOptionPane.showMessageDialog(this, String.format("Thanh toán thành công!\nGiá cuối: %f VND", finalPrice));
    }

    private void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        discountCodeField.setText("");
        departureCombo.setSelectedIndex(0);
        destinationCombo.setSelectedIndex(0);
        dateCombo.setSelectedIndex(0);
        timeCombo.removeAllItems();
        for (String time : getAvailableTimes((String) dateCombo.getSelectedItem())) {
            timeCombo.addItem(time);
        }
        busTypeCombo.setSelectedIndex(0);
        ticketQuantityCombo.setSelectedIndex(0);
        momoRadio.setSelected(false);
        zaloRadio.setSelected(false);
        vnPayRadio.setSelected(false);
        bankRadio.setSelected(false);
        cashRadio.setSelected(false);
        tripListModel.clear();
        currentState = new InitialState();
        JOptionPane.showMessageDialog(this, "Đã làm mới !");
    }
}
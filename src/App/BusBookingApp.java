package App;

import controller.BookingController;
import model.PaymentType;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BusBookingApp extends JFrame {
    private JTextField nameField, phoneField, discountCodeField;
    private JComboBox<String> departureCombo, destinationCombo, dateCombo, timeCombo, busTypeCombo, ticketQuantityCombo;
    private JRadioButton momoRadio, zaloRadio, vnPayRadio, bankRadio, cashRadio;
    private JButton searchButton, payButton, clearButton;
    private JList<String> tripList;
    private DefaultListModel<String> tripListModel;
    private JTextArea bookedTicketsArea;
    private BookingController controller;

    public BusBookingApp() {
        setTitle("Bus Booking App");
        setSize(1150, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLocation(100, 100);
        setLayout(new BorderLayout(10, 10));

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
        searchButton.addActionListener(e -> controller.searchTripClicked());
        buttonPanel.add(searchButton);

        clearButton = new JButton("Làm mới");
        clearButton.setFont(largeFont);
        clearButton.addActionListener(e -> controller.clearForm());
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
        payButton.addActionListener(e -> controller.processPaymentClicked());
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

        // Khởi tạo Controller sau khi giao diện đã tạo xong
        this.controller = new BookingController(this);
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

    // --- GETTERS & UI MANIPULATION METHODS FOR CONTROLLER ---
    
    public String getBusType() {
        return (String) busTypeCombo.getSelectedItem();
    }

    public String getTicketQuantity() {
        return (String) ticketQuantityCombo.getSelectedItem();
    }

    public String getDeparture() {
        return (String) departureCombo.getSelectedItem();
    }

    public String getDestination() {
        return (String) destinationCombo.getSelectedItem();
    }

    public String getSelectedTime() {
        return (String) timeCombo.getSelectedItem();
    }

    public String getSelectedDate() {
        return (String) dateCombo.getSelectedItem();
    }

    public String getCustomerName() {
        return nameField.getText().trim();
    }

    public String getCustomerPhone() {
        return phoneField.getText().trim();
    }

    public String getDiscountCode() {
        return discountCodeField.getText().trim();
    }

    public String getSelectedTrip() {
        return tripList.getSelectedValue();
    }

    public PaymentType getSelectedPaymentType() {
        if (momoRadio.isSelected()) return PaymentType.MOMO;
        if (zaloRadio.isSelected()) return PaymentType.ZALOPAY;
        if (vnPayRadio.isSelected()) return PaymentType.VNPAY;
        if (bankRadio.isSelected()) return PaymentType.BANK;
        if (cashRadio.isSelected()) return PaymentType.CASH;
        return null;
    }

    public void clearTripsList() {
        tripListModel.clear();
    }

    public void addTripToList(String tripInfo) {
        tripListModel.addElement(tripInfo);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public void addBookedTicket(String ticketInfo) {
        bookedTicketsArea.append(ticketInfo);
    }

    public void resetForm() {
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
        
        // This is needed to visually clear radio buttons grouping
        ButtonGroup group = new ButtonGroup();
        group.add(momoRadio);
        group.add(zaloRadio);
        group.add(vnPayRadio);
        group.add(bankRadio);
        group.add(cashRadio);
        group.clearSelection();

        tripListModel.clear();
    }
}
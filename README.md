# Bus Booking App 🚌

Đồ án ứng dụng đặt vé xe khách viết bằng ngôn ngữ Java (Swing GUI), sử dụng Maven làm công cụ quản lý dự án. Dự án được phát triển và thiết kế nhằm thực hành việc áp dụng các mẫu thiết kế hướng đối tượng (Design Patterns) và cấu trúc kiến trúc phần mềm sạch (MVC).

## 🚀 Tính năng chính
- **Tìm kiếm chuyến xe**: Lọc chuyến xe linh hoạt dựa trên điểm đi, điểm đến, loại xe, ngày đi, khung giờ và số lượng vé trống.
- **Tính toán giá vé & Áp dụng ưu đãi**: Hỗ trợ áp dụng mã giảm giá động (ví dụ: `toilasinhvien` giảm 20%, `khachhangvip` giảm 10%).
- **Linh hoạt phương thức thanh toán**: Tích hợp nhiều lựa chọn ví điện tử/ngân hàng (Momo, Zalopay, Vnpay, Chuyển khoản, Tiền mặt).
- **Lưu trữ dữ liệu động**: Dữ liệu chuyến xe được lưu trữ và nạp động từ file cấu hình JSON (`trips.json`).
- **Giao diện thân thiện**: Sử dụng thư viện giao diện hiện đại **FlatLaf** để mang lại trải nghiệm tối giản và hiện đại cho ứng dụng Swing.

---

## 🏗️ Kiến trúc & Design Patterns áp dụng

Ứng dụng được thiết kế theo mô hình **MVC (Model-View-Controller)** giúp tách biệt rõ ràng giữa giao diện hiển thị và logic nghiệp vụ.

### 1. Kiến trúc MVC
- **Model**: Nằm trong package `model` (ví dụ: `Trip.java`) quản lý các thực thể dữ liệu.
- **View**: Lớp `BusBookingApp.java` (Swing JFrame) chịu trách nhiệm hiển thị giao diện và nhận tương tác từ người dùng.
- **Controller**: Lớp `BookingController.java` xử lý toàn bộ luồng nghiệp vụ ứng dụng và cập nhật trạng thái hiển thị.

### 2. Design Patterns áp dụng
- **Builder Pattern (`Ticket.java`)**: Dùng để khởi tạo đối tượng vé (`Ticket`) với rất nhiều trường dữ liệu phức tạp một cách trực quan, sạch sẽ và an toàn.
- **Decorator Pattern (`TicketPrice`, `BaseTicketPrice`, `StudentDiscount`, `VIPDiscount`)**: Áp dụng tính giá vé linh hoạt. Dễ dàng lồng ghép các lớp giảm giá chồng lên giá gốc (BasePrice) mà không làm biến đổi cấu trúc lớp chính.
- **Factory Pattern (`PaymentFactory`)**: Khởi tạo phương thức thanh toán động (`MomoPayment`, `ZaloPayPayment`, v.v.) dựa trên thông tin người dùng chọn trên giao diện.
- **State Pattern (`BookingState`, `InitialState`, `TripSelectedState`, `PaymentCompletedState`)**: Quản lý vòng đời trạng thái của một phiên đặt vé (chưa chọn chuyến -> đã chọn chuyến -> đã thanh toán). Ngăn chặn người dùng thực hiện các hành động sai quy trình (ví dụ: bấm thanh toán khi chưa tìm chuyến xe).

---

## 📁 Cấu trúc thư mục dự án
```text
BusBookingApp/
│
├── src/
│   ├── App/
│   │   ├── Main.java               # Điểm chạy chương trình chính
│   │   └── BusBookingApp.java      # Giao diện Swing (View)
│   │
│   ├── builder/
│   │   └── Ticket.java             # Builder Pattern cho Vé xe
│   │
│   ├── controller/
│   │   └── BookingController.java  # Điều phối xử lý logic (Controller)
│   │
│   ├── decorator/
│   │   └── ...                     # Decorator Pattern cho giảm giá vé
│   │
│   ├── factory/
│   │   └── ...                     # Factory Pattern cho Cổng thanh toán
│   │
│   ├── model/
│   │   ├── Trip.java               # Model chuyến xe
│   │   ├── BusType.java            # Enum loại xe
│   │   └── PaymentType.java        # Enum hình thức thanh toán
│   │
│   ├── resources/
│   │   └── trips.json              # File cơ sở dữ liệu chuyến xe (JSON)
│   │
│   ├── service/
│   │   └── TripService.java        # Đọc/ghi dữ liệu chuyến xe từ file JSON
│   │
│   └── state/
│       └── ...                     # State Pattern quản lý trạng thái đặt vé
│
├── pom.xml                         # Cấu hình Maven & dependencies
└── README.md                       # Tài liệu hướng dẫn dự án
```

---

## 🛠️ Hướng dẫn cài đặt và chạy ứng dụng

### Yêu cầu hệ thống
- Máy tính đã cài đặt **Java Development Kit (JDK 8)** hoặc mới hơn.
- Cài đặt **Apache Maven** (để quản lý thư viện và biên dịch).

### Cách khởi chạy dự án

1. **Clone dự án về máy**:
   ```bash
   git clone https://github.com/Huynguyen2809/BusBookingApp.git
   cd BusBookingApp
   ```

2. **Biên dịch và đóng gói ứng dụng**:
   ```bash
   mvn clean package
   ```

3. **Chạy ứng dụng bằng Maven**:
   ```bash
   mvn exec:java -Dexec.mainClass="App.Main"
   ```
   *Hoặc bạn có thể chạy trực tiếp file JAR đã đóng gói trong thư mục `target/`:*
   ```bash
   java -jar target/bus-booking-app-1.0-SNAPSHOT.jar
   ```

---

## 📝 Mã Giảm Giá Khả Dụng (Thử Nghiệm)
Khi tiến hành thanh toán, bạn có thể nhập các mã sau vào ô **Mã giảm giá** để kiểm tra tính năng Decorator:
- `toilasinhvien`: Giảm **20%** giá vé cơ bản.
- `khachhangvip`: Giảm **10%** giá vé cơ bản.

# TÀI LIỆU ĐẶC TẢ HỆ THỐNG (SRS)
**Dự án:** Hệ thống Quản lý Khách sạn & Resort

---

## 1. GIỚI THIỆU

### 1.1. Mục đích
Tài liệu này cung cấp mô tả chi tiết về các yêu cầu phần mềm cho Hệ thống Quản lý Khách sạn & Resort. Tài liệu đóng vai trò là cơ sở để đội ngũ phát triển, kiểm thử viên và các bên liên quan nắm bắt toàn diện về tính năng, kiến trúc và cơ sở dữ liệu của hệ thống trước khi tiến hành xây dựng.

### 1.2. Phạm vi hệ thống
Hệ thống là một giải pháp phần mềm toàn diện giúp số hóa quy trình vận hành của khách sạn/resort. Hệ thống bao gồm 3 phân hệ chính:
* **Đặt phòng (Reservation/Booking):** Quản lý luồng đặt phòng từ khách hàng và lễ tân.
* **Quản lý phòng (Room Management):** Quản lý trạng thái vật lý của phòng và quy trình Check-in/Check-out.
* **Thanh toán (Payment):** Xử lý giao dịch trực tuyến, tại quầy, xuất hóa đơn và quản lý doanh thu.

### 1.3. Đối tượng người dùng (Actors)
* **Khách hàng (Customer):** Người tìm kiếm, đặt phòng và thanh toán dịch vụ trực tuyến.
* **Lễ tân (Receptionist):** Nhân viên thực hiện đón tiếp, quản lý lịch đặt phòng, điều phối phòng và hỗ trợ thanh toán tại quầy.
* **Quản lý (Manager):** Người cấu hình hệ thống, quản lý hạng phòng, giá cả và theo dõi báo cáo kinh doanh.

---

## 2. KIẾN TRÚC HỆ THỐNG (USE CASE)

Kiến trúc nghiệp vụ tổng thể của hệ thống được mô tả thông qua sơ đồ Use Case dưới đây. 

```mermaid
flowchart LR
    Customer((Khách hàng))
    Receptionist((Lễ tân))
    Manager((Quản lý))

    subgraph PMS [Hệ thống Quản lý Khách sạn & Resort]
        direction TB
        UC_Search([Tìm kiếm & Xem thông tin phòng])
        UC_BookWeb([Đặt phòng trực tuyến])
        UC_Cancel([Hủy đặt phòng])
        UC_PayWeb([Thanh toán trực tuyến])
        UC_History([Xem lịch sử & Hóa đơn])

        UC_BookManual([Tạo đơn đặt phòng thủ công])
        UC_CheckInOut([Thực hiện Check-in / Check-out])
        UC_RoomStatus([Cập nhật trạng thái phòng])
        UC_PayDesk([Thanh toán & Xuất hóa đơn tại quầy])

        UC_ManageRoom([Quản lý danh mục & Giá phòng])
        UC_Policy([Cấu hình chính sách hủy phạt 24h])
        UC_Report([Xem báo cáo & Thống kê doanh thu])
        UC_UserAuth([Phân quyền tài khoản Lễ tân])

        UC_Refund([Xử lý hoàn tiền / Thu phí phạt])
    end

    Customer --- UC_Search
    Customer --- UC_BookWeb
    Customer --- UC_PayWeb
    Customer --- UC_Cancel
    Customer --- UC_History

    Receptionist --- UC_BookManual
    Receptionist --- UC_CheckInOut
    Receptionist --- UC_RoomStatus
    Receptionist --- UC_PayDesk
    Receptionist --- UC_Cancel

    Manager --- UC_ManageRoom
    Manager --- UC_Policy
    Manager --- UC_Report
    Manager --- UC_UserAuth

    UC_Cancel -. "<<include>>" .-> UC_Refund
```

---

## 3. ĐẶC TẢ CHỨC NĂNG (USER STORIES)

### 3.1. Đối với Khách hàng (Customer)
**Phân hệ Đặt phòng:**
* **US1.01:** Là một Khách hàng, tôi muốn tìm kiếm phòng trống theo khoảng thời gian, số lượng người và loại phòng.
* **US1.02:** Là một Khách hàng, tôi muốn xem thông tin chi tiết của phòng (hình ảnh, tiện ích, giá cả) để đưa ra quyết định.
* **US1.03:** Là một Khách hàng, tôi muốn đặt phòng trực tuyến và nhận được email xác nhận ngay lập tức.
* **US1.04:** Là một Khách hàng, tôi muốn tự thao tác hủy đặt phòng miễn phí trên hệ thống nếu thực hiện trước 24 giờ (tính từ thời điểm Check-in).
* **US1.05:** Là một Khách hàng, tôi muốn nhận được cảnh báo về phí phạt nếu thao tác hủy phòng trong vòng 24 giờ trước giờ Check-in.

**Phân hệ Thanh toán:**
* **US1.06:** Là một Khách hàng, tôi muốn thanh toán trực tuyến qua thẻ tín dụng/ví điện tử.
* **US1.07:** Là một Khách hàng, tôi muốn hệ thống tự động hoàn tiền hoặc giữ lại cấn trừ phí phạt tùy thuộc vào thời điểm tôi hủy phòng (trước/sau 24h).
* **US1.08:** Là một Khách hàng, tôi muốn xem lại lịch sử đặt phòng và hóa đơn điện tử.

### 3.2. Đối với Lễ tân (Receptionist)
**Phân hệ Đặt phòng:**
* **US2.01:** Là một Lễ tân, tôi muốn tự tạo mới đơn đặt phòng (walk-in hoặc qua điện thoại) trên hệ thống.
* **US2.02:** Là một Lễ tân, tôi muốn xem danh sách khách dự kiến đến (Arrival List) và dự kiến đi (Departure List) trong ngày.
* **US2.03:** Là một Lễ tân, tôi muốn nhận thông báo tức thì khi có khách hàng vừa thực hiện hủy phòng trực tuyến để kịp thời mở bán lại.
* **US2.04:** Là một Lễ tân, tôi muốn có khả năng thực hiện thao tác hủy phòng thay cho khách hàng và hệ thống vẫn phải áp dụng đúng logic tính phí hủy trước/sau 24h.

**Phân hệ Quản lý phòng:**
* **US2.05:** Là một Lễ tân, tôi muốn thực hiện quy trình Check-in và Check-out nhanh chóng trên hệ thống.
* **US2.06:** Là một Lễ tân, tôi muốn xem sơ đồ trạng thái phòng theo thời gian thực (Trống, Đang có khách, Đang dọn dẹp, Đang bảo trì).
* **US2.07:** Là một Lễ tân, tôi muốn cập nhật thủ công trạng thái phòng.
* **US2.08:** Là một Lễ tân, tôi muốn xử lý yêu cầu đổi phòng cho khách trong trường hợp phòng hiện tại có sự cố.

**Phân hệ Thanh toán:**
* **US2.09:** Là một Lễ tân, tôi muốn cập nhật các khoản phụ phí phát sinh vào tài khoản phòng của khách để hệ thống tự động cộng dồn.
* **US2.10:** Là một Lễ tân, tôi muốn xuất hóa đơn tổng hợp và thực hiện quy trình thanh toán tại quầy lúc khách Check-out.

### 3.3. Đối với Quản lý (Manager)
**Phân hệ Quản lý phòng & Hệ thống:**
* **US3.01:** Là một Quản lý, tôi muốn Thêm/Sửa/Xóa thông tin các hạng phòng và danh sách phòng vật lý.
* **US3.02:** Là một Quản lý, tôi muốn cài đặt và điều chỉnh giá phòng theo mùa hoặc thiết lập các mã khuyến mãi.
* **US3.03:** Là một Quản lý, tôi muốn có giao diện cấu hình chính sách hủy phòng (thời gian 24h/48h, tỷ lệ % phí phạt).
* **US3.04:** Là một Quản lý, tôi muốn cấp phát tài khoản và phân quyền cho nhân viên.

**Phân hệ Thanh toán (Báo cáo & Thống kê):**
* **US3.05:** Là một Quản lý, tôi muốn xem các báo cáo tổng hợp doanh thu theo ngày, tuần, tháng.
* **US3.06:** Là một Quản lý, tôi muốn xem báo cáo chi tiết về số lượng phòng bị hủy và tổng doanh thu từ phí phạt hủy phòng (Cancellation fee revenue).
* **US3.07:** Là một Quản lý, tôi muốn xem biểu đồ thống kê tỷ lệ lấp đầy phòng.

---

## 4. THIẾT KẾ DATABASE (ERD)

Mô hình dữ liệu được thiết kế nhằm giải quyết triệt để bài toán biến động giá, chính sách hủy phòng và mối quan hệ phức tạp giữa các Đơn đặt phòng và Phòng vật lý.

```mermaid
erDiagram
    USERS {
        int user_id PK
        string full_name
        string email
        string phone_number
        string password_hash
        string role "Customer, Receptionist, Manager"
        datetime created_at
    }

    ROOM_TYPES {
        int room_type_id PK
        string type_name "VD: Standard, Deluxe, Suite"
        decimal base_price
        int capacity "Số người tối đa"
        string description
    }

    ROOMS {
        int room_id PK
        string room_number "VD: P101, P102"
        int room_type_id FK
        string status "Available, Occupied, Cleaning, Maintenance"
    }

    BOOKINGS {
        int booking_id PK
        int customer_id FK "Reference USERS (Khách hàng)"
        int created_by FK "Reference USERS (Lễ tân tạo hộ)"
        datetime check_in_date
        datetime check_out_date
        decimal total_price "Tổng chi phí của đơn đặt"
        string status "Enum: PENDING, CONFIRMED, CANCELLED"
        datetime canceled_at "Lưu thời điểm hủy để tính policy 24h"
    }

    BOOKING_ROOMS {
        int booking_room_id PK
        int booking_id FK
        int room_id FK
        decimal price_at_booking "Lưu lại giá phòng tại thời điểm chốt đơn"
    }

    PAYMENTS {
        int payment_id PK
        int booking_id FK
        decimal amount
        string payment_method "Credit Card, E-Wallet, Cash"
        string payment_type "Deposit, Final, Refund, Penalty"
        string status "Success, Failed, Pending"
        datetime transaction_date
    }

    USERS ||--o{ BOOKINGS : "Places (Khách đặt)"
    USERS ||--o{ BOOKINGS : "Creates (Lễ tân tạo)"
    
    ROOM_TYPES ||--|{ ROOMS : "Defines"
    
    BOOKINGS ||--|{ BOOKING_ROOMS : "Contains"
    ROOMS ||--o{ BOOKING_ROOMS : "Reserved in"
    
    BOOKINGS ||--o{ PAYMENTS : "Has transactions"
```

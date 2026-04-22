# Phần 1 - Phân tích

## 1. So sánh HQL và Native Query

### HQL
- HQL truy vấn theo Entity và thuộc tính của class Java
- Không truy vấn trực tiếp theo tên bảng và tên cột trong database
- Ví dụ: from Medicine m where m.expiryDate < :currentDate

### Native Query
- Native Query là câu SQL thuần chạy trực tiếp trên database
- Truy vấn theo tên bảng và tên cột thật trong DB
- Ví dụ: SELECT * FROM medicines WHERE expiry_date < ?

---

## 2. HQL và Native Query khác nhau như thế nào?

### HQL
- Dùng tên class Java và field của entity
- Độc lập hơn với cấu trúc vật lý của database
- Code dễ bảo trì hơn
- Phù hợp với ORM

### Native Query
- Dùng trực tiếp tên bảng, tên cột trong database
- Phụ thuộc chặt vào cấu trúc DB
- Khi đổi tên bảng hoặc cột, code dễ bị lỗi
- Phù hợp khi cần dùng SQL đặc thù của hệ quản trị CSDL

---

## 3. Tại sao HQL giúp mã nguồn an toàn hơn khi cấu hình Database thay đổi?

HQL làm việc thông qua Entity mapping, nên Java code chỉ cần quan tâm:

- tên class
- tên thuộc tính của object

Ví dụ:
- Class: Medicine
- Field: expiryDate

Nếu trong database đổi tên cột từ expiry_date thành expired_at, chỉ cần sửa mapping trong Entity bằng @Column(name = "expired_at"), còn câu HQL vẫn giữ nguyên:

from Medicine m where m.expiryDate < :currentDate

👉 Vì vậy:
- giảm phụ thuộc trực tiếp vào DB
- hạn chế lỗi hàng loạt khi đổi cấu trúc bảng/cột
- code dễ bảo trì hơn SQL thuần

---

## 4. Tại sao nên truyền tham số bằng :paramName?

Dùng named parameter như :currentDate giúp:

- tránh nối chuỗi thủ công
- an toàn hơn trước SQL Injection
- code rõ ràng, dễ đọc
- dễ bảo trì khi có nhiều tham số

Ví dụ:
from Medicine m where m.expiryDate < :currentDate
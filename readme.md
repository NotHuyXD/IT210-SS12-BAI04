1. Spring Boot quản lý các cấu hình mặc định (Default Properties) như thế nào?
   Spring Boot hoạt động theo triết lý "Convention over Configuration" (Quy ước thay vì cấu hình). Nó sở hữu một bộ giá trị mặc định khổng lồ cho hầu hết mọi thứ (từ cổng 8080, định dạng JSON, cho đến kết nối database).
   Cơ chế quản lý cấu hình của Spring Boot cho phép ta ghi đè (override) các giá trị này thông qua nhiều nguồn theo thứ tự ưu tiên nhất định (Externalized Configuration). Thứ tự phổ biến nhất là:

Tham số dòng lệnh (Command line arguments).

Biến môi trường (System Environment Variables).

File cấu hình bên ngoài (application.properties hoặc application.yml).

2. Tìm danh sách các cấu hình này ở đâu?
   Bạn có thể tìm thấy danh sách đầy đủ tất cả các thuộc tính cấu hình mặc định tại:

Tài liệu chính thức: Mục "Common Application Properties" trong trang chủ của Spring Boot (docs.spring.io).

Trong mã nguồn: Bạn có thể xem trực tiếp trong các file .jar của thư viện spring-boot-autoconfigure, thường là các class có hậu tố Properties (ví dụ: ServerProperties.class quản lý cổng và context path).
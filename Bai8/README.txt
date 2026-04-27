Thư mục target là gì?
Đây là thư mục đầu ra (output directory) mặc định do Maven tự động tạo ra.
Nó chứa tất cả các kết quả của quá trình build, bao gồm: các file bytecode đã biên dịch (.class), báo cáo test (như của JaCoCo),
và quan trọng nhất là file sản phẩm cuối cùng (artifact) như .jar hoặc .war. Khi chạy lệnh mvn clean, Maven sẽ xóa toàn bộ thư
mục này để đảm bảo bản build sau hoàn toàn sạch.

Pha package trong Maven là gì?
Đây là một giai đoạn (phase) nằm trong vòng đời xây dựng (build lifecycle) mặc định của Maven.
Pha package sẽ chạy ngay sau khi code đã được compile (biên dịch) và pass qua toàn bộ các Unit Test.
Nhiệm vụ của nó là lấy các file .class đã biên dịch và đóng gói chúng lại thành một định dạng có thể phân phối được
(ở đây là file JAR), sẵn sàng để đem đi triển khai hoặc chạy trên môi trường khác mà không cần đến IDE.
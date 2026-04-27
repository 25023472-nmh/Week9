package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderService {
    // 1. Khởi tạo Logger chuẩn từ SLF4J
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public void processData(String username, int userId) {
        // KHÔNG DÙNG: System.out.println("Bắt đầu xử lý cho " + username);

        // 2. Dùng INFO để theo dõi mốc quan trọng + Parameterized Logging {}
        logger.info("Bat dau xu li du lieu nguoi dung: {} (ID: {})", username, userId);

        try {
            // Giả lập một tiến trình gây lỗi
            if (userId < 0) {
                throw new IllegalArgumentException("ID nguoi dung khong the la so am");
            }

            // Xử lý thành công
            logger.info("Hoan tat xu li cho nguoi dung: {}", username);

        } catch (Exception e) {
            // 3. Dùng ERROR để xử lý ngoại lệ và ghi lại stack trace
            logger.error("Da xay ra loi khi xu li cho nguoi dung ID: {}", userId, e);
        }
    }
}
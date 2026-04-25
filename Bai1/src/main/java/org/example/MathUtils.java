package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class MathUtils {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public static int max(int a, int b) {
        logger.info("Đang tìm số lớn nhất giữa {} và {}", a, b);
        if (a >= b) return a;
        return b;
    }

    public static int divide(int a, int b) {
        logger.info("Đang thực hiện phép chia: {} / {}", a, b);
        if (b == 0) {
            logger.error("Lỗi: Chia cho số 0!");
            throw new IllegalArgumentException("Divider must not be zero");
        }
        return a / b;
    }
}
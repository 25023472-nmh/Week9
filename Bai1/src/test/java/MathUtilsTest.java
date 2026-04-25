import org.example.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kiểm thử các hàm toán học")
class MathUtilsTest {

    @Test
    @DisplayName("Test hàm tìm số lớn nhất")
    void testMax() {
        assertAll(
                () -> assertEquals(10, MathUtils.max(10, 5)),
                () -> assertEquals(10, MathUtils.max(5, 10)),
                () -> assertEquals(5, MathUtils.max(5, 5))
        );
    }

    @Test
    @DisplayName("Test hàm chia bình thường")
    void testDivide() {
        assertEquals(2, MathUtils.divide(10, 5));
    }

    @Test
    @DisplayName("Test ngoại lệ khi chia cho 0")
    void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            MathUtils.divide(10, 0);
        });
        assertEquals("Divider must not be zero", exception.getMessage());
    }
}
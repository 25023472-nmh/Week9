import org.example.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {

    @Test
    public void testAddSuccess() {
        MathUtils math = new MathUtils();
        assertEquals(6, math.add(2, 3), "Hàm add hoạt động sai!");
    }
}
import org.example.*;

import org.junit.jupiter.api.Test;

public class OrderServiceTest {

    @Test
    public void testProcessData() {
        OrderService orderService = new OrderService();

        System.out.println("--- BAI 9 - CHU KI: NgoMinhHieu ---");

        // Trường hợp 1: Chạy thành công (Kích hoạt log INFO)
        orderService.processData("Ngo Minh Hieu", 101);

        // Trường hợp 2: Chạy báo lỗi (Kích hoạt log ERROR)
        orderService.processData("Ngo Minh Hieu", -1);
    }
}
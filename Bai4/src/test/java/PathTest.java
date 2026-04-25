

import org.junit.jupiter.api.Test;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PathTest {


    @Test
    void testHardcodedPath_FailsOnLinuxAndMac() {
        String expectedPath = "config\\settings.xml"; // Code cứng kiểu Windows
        File file = new File("config", "settings.xml");


        assertEquals(expectedPath, file.getPath(), "Đường dẫn bị code cứng dấu gạch chéo!");
    }


    @Test
    void testCrossPlatformPath_PassesEverywhere() {
        Path path = Paths.get("config", "settings.xml");
        String actualPath = path.toString();

        assertTrue(actualPath.contains("config"), "Đường dẫn thiếu thư mục config");
        assertTrue(actualPath.contains("settings.xml"), "Đường dẫn thiếu tên file");
        assertTrue(actualPath.contains(File.separator), "Đường dẫn không dùng chuẩn phân cách của OS");
    }
}
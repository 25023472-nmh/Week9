import org.example.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.*;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount("VNU-123", 1000.0);
    }

    @Test
    public void testWithdrawSuccess() {
        assertTrue(account.withdraw(500.0));
        assertEquals(500.0, account.getBalance());
    }

    @Test
    public void testWithdrawOverBalance() {
        assertFalse(account.withdraw(2000.0));
    }
}
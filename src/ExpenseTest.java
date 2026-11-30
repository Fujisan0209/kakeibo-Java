import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpenseTest {
    @Test
    void create_zeroAmount_throws() {
        assertThrows(IllegalArgumentException.class, () -> new Expense(LocalDate.of(2026, 11, 30), Category.DAILY, 0));
    }
}

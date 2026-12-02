import java.time.LocalDate;
import java.time.YearMonth;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SpecialExpenseTest {
    @Test
    void create_blankDescription_throws() {
        assertThrows(IllegalArgumentException.class, () -> new SpecialExpense(LocalDate.of(2026, 12, 3), "  ", 33));
    }
}

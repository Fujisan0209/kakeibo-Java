import java.time.LocalDate;
import java.time.YearMonth;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BudgetTest {
    @Test 
    void isFor_otherMonth_returnsFalse() {
        Budget b = new Budget(YearMonth.of(2026, 12), 100)

;       // assertEquals(false, b.isFor(LocalDate.of(2026, 11, 30)));
        assertFalse(b.isFor(LocalDate.of(2026, 11, 30)));
        
    }   
}

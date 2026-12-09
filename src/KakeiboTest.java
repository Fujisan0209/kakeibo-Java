import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.*;

class KakeiboTest {
    @Test
    void remaining_twoExpenses_returnsRest() {
        Kakeibo k = new Kakeibo();
        k.setBudget(new Budget(YearMonth.of(2026, 12), 30000));
        k.add(new Expense(LocalDate.of(2026, 12, 1), Category.FOOD, 500));
        k.add(new Expense(LocalDate.of(2026, 12, 3), Category.DAILY, 1200));
        k.add(new Expense(LocalDate.of(2026, 11, 30), Category.HOBBY, 800));
        assertEquals(28300, k.remaining());
    }

    @Test
    void remaining_noBudget_throws() {
        Kakeibo k = new Kakeibo();

        assertThrows(IllegalStateException.class, () -> k.remaining());
    }
}

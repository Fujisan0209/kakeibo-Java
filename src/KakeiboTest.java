import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.*;
import java.util.*;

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

    private static Kakeibo sample() {
        Kakeibo k = new Kakeibo();
        k.setBudget(new Budget(YearMonth.of(2026, 12), 30000));
        k.add(new Expense(LocalDate.of(2026, 12, 1), Category.FOOD, 500));
        k.add(new Expense(LocalDate.of(2026, 12, 1), Category.DAILY, 300));
        k.add(new Expense(LocalDate.of(2026, 12, 3), Category.TRANSPORT, 1200));
        k.add(new Expense(LocalDate.of(2026, 11, 30), Category.HOBBY, 500));

        return k;
    }

    @Test
    void totalByCategory_december() {
        Map<Category, Integer> result = sample().totalByCategory(YearMonth.of(2026, 12));

        assertEquals(500, result.get(Category.FOOD));
        assertEquals(300, result.get(Category.DAILY));
        assertEquals(1200, result.get(Category.TRANSPORT));
        assertEquals(0, result.get(Category.HOBBY));
    }

    @Test
    void dailyAllowance_returns1272() {
        assertEquals(1272, sample().dailyAllowance(LocalDate.of(2026, 12, 10)));
    }

    @Test
    void dailyAllowance_overBudget_returnsZero() {
        Kakeibo k = sample();
        k.add(new Expense(LocalDate.of(2026, 12, 5), Category.HOBBY, 30000));

        assertEquals(0, k.dailyAllowance(LocalDate.of(2026, 12, 10)));
    }

    @Test
    void dailyTotals_december() {
        Map<Integer, Integer> map = sample().dailyTotals(YearMonth.of(2026, 12));

        assertEquals(800, map.get(1));
        assertEquals(0, map.get(2));
        assertEquals(1200, map.get(3));
        assertEquals(31, map.size());
    }
}

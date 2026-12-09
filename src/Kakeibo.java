import java.time.*;
import java.util.*;

public class Kakeibo {
    private List<Expense> expenses = new ArrayList<>();
    private Budget budget = null;

    // 追加
    void add(Expense e) {
        if(e == null) throw new IllegalArgumentException("Expense must not be null");

        expenses.add(e);
    }

    // 予算を入れる
    void setBudget(Budget b) {
        if(b == null) throw new IllegalArgumentException("Budget must not be null");

        budget = b;
    }

    // 月の支出を返す
    int totalSpent(YearMonth ym) {
        return expenses.stream()
            .filter(e -> YearMonth.from(e.date()).equals(ym))
            .mapToInt(Expense::amount)
            .sum();
    }

    // 予算の残高
    int remaining() {
        if(budget == null) throw new IllegalStateException("budget is not set");

        return budget.amount() - totalSpent(budget.yearMonth());
    }
}
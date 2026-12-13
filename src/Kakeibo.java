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

    // ym の月の支出を、項目ごとに足して返す
    Map<Category, Integer> totalByCategory(YearMonth ym) {
        if(ym == null) throw new IllegalArgumentException("YearMonth must not be null");

        Map<Category, Integer> result = new EnumMap<>(Category.class);
        for(Category c : Category.values()) {
            result.put(c, 0);
        }
        for(Expense e : expenses) {
            if(YearMonth.from(e.date()).equals(ym)) {
                result.put(e.category(), result.get(e.category()) + e.amount());
            }
        }
        return result;
    }

    // 「あと使える金額 ÷ 残りの日数」を返す
    int dailyAllowance(LocalDate today) {
        if(today == null) throw new IllegalArgumentException("LocalDate must not be null");

        int balance = remaining();
        if(!budget.isFor(today)) throw new IllegalArgumentException("today is not budget month");

        int days = YearMonth.from(today).lengthOfMonth();
        int restdays = days - today.getDayOfMonth() + 1;
        if(balance < 0) return 0;

        return balance / restdays;
    }

    // 月の1日ずつの支出を返す
    Map<Integer, Integer> dailyTotals(YearMonth ym) {
        if(ym == null) throw new IllegalArgumentException("YearMonth must not be null");

        Map<Integer, Integer> result = new TreeMap<>();
        for(int d = 1; d <= ym.lengthOfMonth(); d++) {
            result.put(d, 0);
        }

        for(Expense e : expenses) {
            if(YearMonth.from(e.date()).equals(ym)) {
                result.put(e.date().getDayOfMonth(), result.get(e.date().getDayOfMonth()) + e.amount());
            }
        }
        return result;
    }
}
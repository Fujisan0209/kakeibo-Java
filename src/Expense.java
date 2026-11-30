
import java.time.LocalDate;

record Expense(LocalDate date, Category category, int amount) {
    Expense {
        if(date == null) throw new IllegalArgumentException("date must not be null");
        if(category == null) throw new IllegalArgumentException("category must not be null");
        if(amount <= 0) throw new IllegalArgumentException("amount must not be null");
    }
}
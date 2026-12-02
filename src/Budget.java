import java.time.*;

record Budget(YearMonth yearMonth, int amount) {
    Budget {
        if(yearMonth == null) throw new IllegalArgumentException("yearMonth must not be null");
        if(amount <= 0) throw new IllegalArgumentException("amount must be positive");
    }

    // その日付がこの予算の月かどうかを答える
    public boolean isFor(LocalDate date) {
        return yearMonth.equals(YearMonth.from(date));
    }
}

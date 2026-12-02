import java.time.*;

record SpecialExpense(LocalDate date, String description, int amount) {
    SpecialExpense {
        if(date == null) throw new IllegalArgumentException("date must not be null");
        if(description == null) throw new IllegalArgumentException("description must not be null");
        if(description.isBlank()) throw new IllegalArgumentException("description must not be blank");
        if(amount <= 0) throw new IllegalArgumentException("amount must be positive");
    }
}

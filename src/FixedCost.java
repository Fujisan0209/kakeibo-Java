record FixedCost(String name, int amount, int dayOfMonth) {
    FixedCost {
        if(name == null) throw new IllegalArgumentException("name must not be null");
        if(name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        if(amount <= 0) throw new IllegalArgumentException("amount must be positive");
        if(dayOfMonth < 1 || 31 < dayOfMonth) throw new IllegalArgumentException("dayOfMonth nust be 1 ~ 31");
    }
}

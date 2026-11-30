public enum Category {
    FOOD("食費"),
    DAILY("日用品"),
    TRANSPORT("交通"),
    HOBBY("趣味");

    private final String label;

    private Category(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
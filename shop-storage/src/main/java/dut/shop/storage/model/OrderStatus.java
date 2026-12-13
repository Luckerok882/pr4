package dut.shop.storage.model;

public enum OrderStatus {
    NEW("Нове"),
    PROCESSING("В обробці"),
    DONE("Виконано"),
    FAILED("Помилка");

    private final String title;

    OrderStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

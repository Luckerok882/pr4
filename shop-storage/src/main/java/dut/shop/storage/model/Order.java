package dut.shop.storage.model;

import lombok.Getter;

// T може бути тільки Product або його нащадком
@Getter
public class Order<T extends Product> {
    private final long id;
    private final T product;
    private final int quantity;
    private OrderStatus status = OrderStatus.NEW;

    public Order(long id, T product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    // статус змінюють різні потоки, тому synchronized
    public synchronized OrderStatus getStatus() {
        return status;
    }

    public synchronized void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("#%d [%s] %s x%d = %.2f грн (%s)",
                id, product.getCategory(), product.getName(), quantity, getTotalPrice(), getStatus().getTitle());
    }
}

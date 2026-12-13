package dut.shop.storage;

import dut.shop.storage.internal.IdGenerator;
import dut.shop.storage.model.Order;
import dut.shop.storage.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class OrderRepository {
    private final List<Order<? extends Product>> orders = new ArrayList<>();
    private final IdGenerator idGenerator = new IdGenerator();

    public synchronized <T extends Product> Order<T> createOrder(T product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не може бути null");
        }
        Order<T> order = new Order<>(idGenerator.next(), product, quantity);
        orders.add(order);
        return order;
    }

    public synchronized List<Order<? extends Product>> findAll() {
        return new ArrayList<>(orders);
    }

    public synchronized List<Order<? extends Product>> findBy(Predicate<Order<? extends Product>> condition) {
        List<Order<? extends Product>> result = new ArrayList<>();
        for (Order<? extends Product> order : orders) {
            if (condition.test(order)) {
                result.add(order);
            }
        }
        return result;
    }

    // через стирання типів просто так привести Order<?> до Order<T> не можна перевірити,
    // тому спочатку перевіряємо тип товару через Class<T>, а потім робимо приведення
    @SuppressWarnings("unchecked")
    public synchronized <T extends Product> List<Order<T>> findByType(Class<T> type) {
        List<Order<T>> result = new ArrayList<>();
        for (Order<? extends Product> order : orders) {
            if (type.isInstance(order.getProduct())) {
                result.add((Order<T>) order);
            }
        }
        return result;
    }
}

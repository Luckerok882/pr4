package dut.shop.processing;

import dut.shop.processing.exception.WrongProductTypeException;
import dut.shop.storage.model.Order;
import dut.shop.storage.model.Product;
import lombok.Getter;

import java.util.function.Consumer;

// обробник замовлень одного типу товарів
public class OrderProcessor<T extends Product> {
    @Getter
    private final Class<T> type;
    private final Consumer<Order<T>> action;

    public OrderProcessor(Class<T> type, Consumer<Order<T>> action) {
        this.type = type;
        this.action = action;
    }

    @SuppressWarnings("unchecked")
    public void process(Order<? extends Product> order) {
        // під час виконання generic-тип стирається, і каст (Order<T>) нічого не перевірить,
        // тому перевіряємо тип товару вручну, інакше отримали б ClassCastException десь в обробнику
        if (!type.isInstance(order.getProduct())) {
            throw new WrongProductTypeException(type, order.getProduct().getClass());
        }
        action.accept((Order<T>) order);
    }
}

package dut.shop.processing.internal;

import dut.shop.processing.exception.OrderProcessingException;
import dut.shop.storage.model.Order;
import dut.shop.storage.model.Product;

public class OrderValidator {

    public static void validate(Order<? extends Product> order) {
        if (order.getQuantity() <= 0) {
            throw new OrderProcessingException("Замовлення #" + order.getId() + ": кількість має бути більше 0");
        }
        if (order.getProduct().getPrice() <= 0) {
            throw new OrderProcessingException("Замовлення #" + order.getId() + ": некоректна ціна");
        }
    }
}

package dut.shop.processing;

import dut.shop.concurrency.WorkerPool;
import dut.shop.processing.exception.OrderProcessingException;
import dut.shop.processing.exception.UnsupportedProductException;
import dut.shop.processing.internal.OrderValidator;
import dut.shop.storage.model.Order;
import dut.shop.storage.model.OrderStatus;
import dut.shop.storage.model.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class OrderService {
    private final Map<Class<? extends Product>, OrderProcessor<? extends Product>> processors = new HashMap<>();
    private int doneCount = 0;
    private int failedCount = 0;

    public <T extends Product> void register(Class<T> type, Consumer<Order<T>> action) {
        processors.put(type, new OrderProcessor<>(type, action));
    }

    public void processAll(List<Order<? extends Product>> orders, int threadCount) {
        WorkerPool<Order<? extends Product>> pool = new WorkerPool<>("worker", threadCount, this::processOne);
        orders.forEach(pool::submit);
        pool.shutdown();
    }

    private void processOne(Order<? extends Product> order) {
        try {
            OrderValidator.validate(order);
            OrderProcessor<? extends Product> processor = processors.get(order.getProduct().getClass());
            if (processor == null) {
                throw new UnsupportedProductException(order.getProduct());
            }
            order.setStatus(OrderStatus.PROCESSING);
            processor.process(order);
            order.setStatus(OrderStatus.DONE);
            OrderHandlers.log("Замовлення #" + order.getId() + " виконано");
            addResult(true);
        } catch (OrderProcessingException e) {
            order.setStatus(OrderStatus.FAILED);
            OrderHandlers.log("Замовлення #" + order.getId() + " не оброблено: " + e.getMessage());
            addResult(false);
        }
    }

    private synchronized void addResult(boolean success) {
        if (success) {
            doneCount++;
        } else {
            failedCount++;
        }
    }

    public synchronized int getDoneCount() {
        return doneCount;
    }

    public synchronized int getFailedCount() {
        return failedCount;
    }
}

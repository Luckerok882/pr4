package dut.shop.app;

import dut.shop.processing.OrderHandlers;
import dut.shop.processing.OrderProcessor;
import dut.shop.processing.OrderService;
import dut.shop.processing.exception.WrongProductTypeException;
import dut.shop.storage.OrderRepository;
import dut.shop.storage.model.Clothing;
import dut.shop.storage.model.Electronics;
import dut.shop.storage.model.Order;
import dut.shop.storage.model.OrderStatus;
import dut.shop.storage.model.Product;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        OrderRepository repository = new OrderRepository();
        ProductGenerator generator = new ProductGenerator();
        Random random = new Random();

        // посилання на методи як постачальники товарів
        List<Supplier<? extends Product>> suppliers = List.of(generator::electronics, generator::clothing);

        for (int i = 0; i < 10; i++) {
            Product product = suppliers.get(random.nextInt(suppliers.size())).get();
            repository.createOrder(product, generator.quantity());
        }

        // замовлення з помилкою: кількість 0
        repository.createOrder(generator.clothing(), 0);

        // товар, для якого немає обробника
        Product giftCard = new Product("Подарунковий сертифікат", 500) {
            @Override
            public String getCategory() {
                return "Інше";
            }
        };
        repository.createOrder(giftCard, 1);

        System.out.println("=== Усі замовлення ===");
        repository.findAll().forEach(System.out::println);

        OrderService service = new OrderService();
        service.register(Electronics.class, OrderHandlers::handleElectronics);
        service.register(Clothing.class, OrderHandlers::handleClothing);

        System.out.println();
        System.out.println("=== Обробка у 3 потоки ===");
        service.processAll(repository.findAll(), 3);

        System.out.println();
        System.out.println("=== Результат ===");
        repository.findAll().forEach(System.out::println);
        System.out.println("Виконано: " + service.getDoneCount() + ", з помилкою: " + service.getFailedCount());

        System.out.println();
        System.out.println("=== Фільтрація ===");
        List<Order<Electronics>> electronicsOrders = repository.findByType(Electronics.class);
        System.out.println("Замовлень електроніки: " + electronicsOrders.size());
        System.out.println("Замовлень одягу: " + repository.findByType(Clothing.class).size());

        System.out.println("Замовлення дорожчі за 20000 грн:");
        repository.findBy(order -> order.getTotalPrice() > 20000).forEach(System.out::println);

        System.out.println("Невиконані замовлення:");
        repository.findBy(order -> order.getStatus() == OrderStatus.FAILED).forEach(System.out::println);

        // обробник електроніки отримує замовлення одягу
        System.out.println();
        System.out.println("=== Перевірка типів ===");
        OrderProcessor<Electronics> electronicsProcessor =
                new OrderProcessor<>(Electronics.class, OrderHandlers::handleElectronics);
        Order<Clothing> clothingOrder = repository.createOrder(generator.clothing(), 1);
        try {
            electronicsProcessor.process(clothingOrder);
        } catch (WrongProductTypeException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        // так не скомпілюється, бо пакет internal не експортується з модуля shop.storage:
        // dut.shop.storage.internal.IdGenerator generator = new dut.shop.storage.internal.IdGenerator();
        // і так теж, бо shop.concurrency експортує свій пакет тільки для shop.processing:
        // dut.shop.concurrency.WorkerPool<String> pool = null;
    }
}

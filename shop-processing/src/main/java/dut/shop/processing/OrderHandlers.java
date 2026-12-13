package dut.shop.processing;

import dut.shop.storage.model.Clothing;
import dut.shop.storage.model.Electronics;
import dut.shop.storage.model.Order;

// методи обробки, які передаються через посилання на методи (OrderHandlers::handleElectronics)
public class OrderHandlers {

    public static void handleElectronics(Order<Electronics> order) {
        Electronics item = order.getProduct();
        log("Перевірка електроніки " + item.getBrand() + " " + item.getName()
                + ", гарантія " + item.getWarrantyMonths() + " міс.");
        pause(300);
    }

    public static void handleClothing(Order<Clothing> order) {
        Clothing item = order.getProduct();
        log("Пакування одягу " + item.getName() + ", розмір " + item.getSize()
                + ", " + item.getColor() + ", " + item.getMaterial());
        pause(200);
    }

    static void log(String message) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + message);
    }

    // імітація довгої роботи
    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

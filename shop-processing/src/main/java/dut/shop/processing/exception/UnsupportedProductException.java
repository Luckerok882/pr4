package dut.shop.processing.exception;

import dut.shop.storage.model.Product;

public class UnsupportedProductException extends OrderProcessingException {

    public UnsupportedProductException(Product product) {
        super("Немає обробника для категорії \"" + product.getCategory() + "\"");
    }
}

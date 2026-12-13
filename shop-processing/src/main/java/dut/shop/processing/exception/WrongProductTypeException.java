package dut.shop.processing.exception;

public class WrongProductTypeException extends OrderProcessingException {

    public WrongProductTypeException(Class<?> expected, Class<?> actual) {
        super("Очікувався товар типу " + expected.getSimpleName() + ", а прийшов " + actual.getSimpleName());
    }
}

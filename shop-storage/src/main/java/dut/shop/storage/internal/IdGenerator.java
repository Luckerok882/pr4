package dut.shop.storage.internal;

public class IdGenerator {
    private long nextId = 1;

    public synchronized long next() {
        return nextId++;
    }
}

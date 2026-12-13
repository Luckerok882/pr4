package dut.shop.concurrency.internal;

import java.util.LinkedList;

// черга задач для потоків, синхронізація через wait/notifyAll
public class TaskQueue<T> {
    private final LinkedList<T> tasks = new LinkedList<>();
    private boolean closed = false;

    public synchronized void put(T task) {
        if (closed) {
            throw new IllegalStateException("Черга вже закрита");
        }
        tasks.addLast(task);
        notifyAll();
    }

    // повертає null, коли черга закрита і задач більше немає
    public synchronized T take() throws InterruptedException {
        while (tasks.isEmpty() && !closed) {
            wait();
        }
        return tasks.pollFirst();
    }

    public synchronized void close() {
        closed = true;
        notifyAll();
    }
}

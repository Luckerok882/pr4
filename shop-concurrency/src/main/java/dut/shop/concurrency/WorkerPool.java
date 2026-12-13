package dut.shop.concurrency;

import dut.shop.concurrency.internal.TaskQueue;
import dut.shop.concurrency.internal.Worker;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class WorkerPool<T> {
    private final TaskQueue<T> queue = new TaskQueue<>();
    private final List<Thread> threads = new ArrayList<>();

    public WorkerPool(String name, int threadCount, Consumer<T> handler) {
        for (int i = 1; i <= threadCount; i++) {
            Thread thread = new Thread(new Worker<>(queue, handler), name + "-" + i);
            threads.add(thread);
            thread.start();
        }
    }

    public void submit(T task) {
        queue.put(task);
    }

    // закриваємо чергу і чекаємо, поки всі потоки доробять задачі
    public void shutdown() {
        queue.close();
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

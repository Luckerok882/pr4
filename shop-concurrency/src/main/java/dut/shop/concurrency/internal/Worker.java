package dut.shop.concurrency.internal;

import java.util.function.Consumer;

public class Worker<T> implements Runnable {
    private final TaskQueue<T> queue;
    private final Consumer<T> handler;

    public Worker(TaskQueue<T> queue, Consumer<T> handler) {
        this.queue = queue;
        this.handler = handler;
    }

    @Override
    public void run() {
        try {
            T task;
            while ((task = queue.take()) != null) {
                try {
                    handler.accept(task);
                } catch (RuntimeException e) {
                    // щоб одна помилка не вбила весь потік
                    System.out.println("[" + Thread.currentThread().getName() + "] Помилка: " + e.getMessage());
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

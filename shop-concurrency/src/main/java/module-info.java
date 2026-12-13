module shop.concurrency {
    // керувати потоками може тільки модуль обробки замовлень
    exports dut.shop.concurrency to shop.processing;
}

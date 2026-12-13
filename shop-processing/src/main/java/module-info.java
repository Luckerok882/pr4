module shop.processing {
    // transitive: хто підключає processing, автоматично бачить і моделі зі storage
    requires transitive shop.storage;
    requires shop.concurrency;
    requires static lombok;

    exports dut.shop.processing;
    exports dut.shop.processing.exception;
}

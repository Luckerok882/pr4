module shop.storage {
    requires static lombok;

    exports dut.shop.storage;
    exports dut.shop.storage.model;
    // пакет internal не експортується, тому з інших модулів його не видно
}

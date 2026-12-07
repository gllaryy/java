module order.threads {
    requires transitive order.processing;
    requires transitive order.storage;
    exports com.shop.threads;
}
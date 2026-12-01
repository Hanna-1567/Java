module shop.orders {
    requires transitive shop.model;
    // transitive, бо OrderRepository є в публічному API (конструктор OrderProcessor)
    requires transitive shop.storage;

    exports com.shop.orders;
    // com.shop.orders.internal не експортується: це внутрішня реалізація модуля
}

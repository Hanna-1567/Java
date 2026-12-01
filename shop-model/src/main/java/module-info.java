module shop.model {
    requires static lombok;
    requires javafaker;
    // snakeyaml (залежність JavaFaker) використовує java.sql.Date, але як автоматичний модуль
    // не може це оголосити, тому додаємо java.sql у граф модулів тут
    requires java.sql;

    exports com.shop.model;
}

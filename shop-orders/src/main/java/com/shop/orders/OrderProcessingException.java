package com.shop.orders;

/**
 * Помилка обробки замовлення.
 * <p>
 * Java забороняє узагальнені підкласи Throwable ({@code class X<T> extends Exception} не скомпілюється),
 * бо через стирання типів catch не зміг би розрізнити X&lt;A&gt; і X&lt;B&gt;.
 * Тому замовлення зберігається з wildcard-типом {@code Order<?>}.
 */
public class OrderProcessingException extends RuntimeException {
    private final transient Order<?> order;

    public OrderProcessingException(String message, Order<?> order) {
        super(message);
        this.order = order;
    }

    public Order<?> getOrder() {
        return order;
    }
}

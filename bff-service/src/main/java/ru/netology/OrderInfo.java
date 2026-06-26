package ru.netology;

import java.util.List;

public class OrderInfo {
    private Long orderId;
    private Double amount;
    private String currency;
    private List<String> items;

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }
}

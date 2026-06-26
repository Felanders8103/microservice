package ru.netology;

import java.util.List;

public class UserProfile {

    private Long userId;
    private String fullName;
    private String address;
    private String phone;
    private String email;
    private List<OrderInfo> orders;

    // геттеры, сеттеры
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<OrderInfo> getOrders() { return orders; }
    public void setOrders(List<OrderInfo> orders) { this.orders = orders; }
}

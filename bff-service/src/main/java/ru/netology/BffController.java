package ru.netology;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/site-bff")
public class BffController {
    @Value("${user.service.url}")
    private String userServiceUrl;

    @Value("${order.service.url}")
    private String orderServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/user/{userId}")
    public UserProfile getUserProfile(@PathVariable Long userId) {

        Map userData = restTemplate.getForObject(
                userServiceUrl + "/api/users/" + userId, Map.class
        );

        List<Map> ordersData = restTemplate.getForObject(
                orderServiceUrl + "/api/orders/by-user/" + userId, List.class
        );

        UserProfile profile = new UserProfile();
        profile.setUserId(userId);
        profile.setFullName((String) userData.get("fullName"));
        profile.setAddress((String) userData.get("address"));
        profile.setPhone((String) userData.get("phone"));
        profile.setEmail((String) userData.get("email"));

        List<OrderInfo> orders = ordersData.stream().map(order -> {
            OrderInfo info = new OrderInfo();
            info.setOrderId(((Number) order.get("id")).longValue());
            info.setAmount(((Number) order.get("amount")).doubleValue());
            info.setCurrency((String) order.get("currency"));
            info.setItems((List<String>) order.get("items"));
            return info;
        }).toList();

        profile.setOrders(orders);
        return profile;
    }
}

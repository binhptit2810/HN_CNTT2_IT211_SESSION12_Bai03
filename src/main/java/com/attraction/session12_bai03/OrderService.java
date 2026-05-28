package com.attraction.session12_bai03;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order addOrder(Order order) {
        Order newOrder = new Order(
                idGenerator.incrementAndGet(),
                order.getCustomerName(),
                order.getProduct(),
                order.getQuantity(),
                order.getTotalAmount()
        );
        orders.add(newOrder);
        return newOrder;
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order existing = getOrderById(id);
        existing.setCustomerName(updatedOrder.getCustomerName());
        existing.setProduct(updatedOrder.getProduct());
        existing.setQuantity(updatedOrder.getQuantity());
        existing.setTotalAmount(updatedOrder.getTotalAmount());
        return existing;
    }

    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        orders.remove(existing);
    }
}


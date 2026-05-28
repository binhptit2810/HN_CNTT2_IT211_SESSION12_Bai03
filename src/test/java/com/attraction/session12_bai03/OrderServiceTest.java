package com.attraction.session12_bai03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        orderService.addOrder(new Order(null, "Alice", "Book", 2, 40.0));

        List<Order> result = orderService.getAllOrders();

        assertFalse(result.isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order created = orderService.addOrder(new Order(null, "Bob", "Pen", 3, 15.0));

        Order result = orderService.getOrderById(created.getId());

        assertEquals(created.getId(), result.getId());
        assertEquals("Bob", result.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(OrderNotFoundException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order created = orderService.addOrder(new Order(null, "Chris", "Notebook", 1, 25.0));

        assertNotNull(created.getId());
        assertEquals("Chris", created.getCustomerName());
        assertEquals(1, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order created = orderService.addOrder(new Order(null, "Dana", "Bag", 1, 60.0));
        Order update = new Order(null, "Dana Updated", "Backpack", 2, 120.0);

        Order updated = orderService.updateOrder(created.getId(), update);

        assertEquals(created.getId(), updated.getId());
        assertEquals("Dana Updated", updated.getCustomerName());
        assertEquals("Backpack", updated.getProduct());
        assertEquals(2, updated.getQuantity());
        assertEquals(120.0, updated.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        Order first = orderService.addOrder(new Order(null, "Eva", "Phone", 1, 300.0));
        orderService.addOrder(new Order(null, "Finn", "Case", 1, 20.0));

        orderService.deleteOrder(first.getId());

        assertEquals(1, orderService.getAllOrders().size());
    }
}


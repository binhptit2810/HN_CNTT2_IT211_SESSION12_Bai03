package com.attraction.session12_bai03;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnsOkAndArray() throws Exception {
        List<Order> orders = List.of(
                new Order(1L, "Alice", "Book", 2, 40.0),
                new Order(2L, "Bob", "Pen", 3, 15.0)
        );
        given(orderService.getAllOrders()).willReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[1].id").value(2L));
    }

    @Test
    void getOrderById_Found_ReturnsOk() throws Exception {
        given(orderService.getOrderById(1L))
                .willReturn(new Order(1L, "Alice", "Book", 2, 40.0));

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void getOrderById_NotFound_Returns404() throws Exception {
        given(orderService.getOrderById(1L)).willThrow(new OrderNotFoundException(1L));

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_Created_Returns201WithId() throws Exception {
        Order request = new Order(null, "Chris", "Notebook", 1, 25.0);
        Order created = new Order(10L, "Chris", "Notebook", 1, 25.0);
        given(orderService.addOrder(any(Order.class))).willReturn(created);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10L));
    }
}


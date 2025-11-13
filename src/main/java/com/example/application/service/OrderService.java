package com.example.application.service;

import com.example.application.dto.OrderDto;
import java.util.List;

public interface OrderService {

    OrderDto createOrder(OrderDto orderDto);

    void createOrder(String username, Long productId, int quantity);

    OrderDto getOrderById(Long id);
    List<OrderDto> getAllOrders();
    void updateOrder(Long id, OrderDto orderDto);
    void deleteOrder(Long id);
    void cancelOrder(Long id);
    List<OrderDto> getOrdersByProductId(Long productId);

    boolean isOrderOwnedByUser(Long orderId, String username);
    void updateOrderStatus(Long orderId, String status);

    List<OrderDto> getOrdersByUser(String username);

    List<OrderDto> getOrdersByUserEmail(String email);

    OrderDto findExistingUnpaidOrder(String userEmail, Long productId);
    OrderDto findByRazorpayOrderId(String razorpayOrderId);



    void updateOrderPaymentDetails(Long orderId, String paymentId, String orderIdRazorpay, String signature);

}

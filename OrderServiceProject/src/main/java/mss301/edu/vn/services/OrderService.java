package mss301.edu.vn.services;

import mss301.edu.vn.dtos.OrderDTO;
import mss301.edu.vn.pojos.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface OrderService {
    Order createOrder(OrderDTO request);

    List<Order> getAllOrders();

    Optional<Order> getOrderById(int odderId);

    void deleteOrder(int orderId);
}

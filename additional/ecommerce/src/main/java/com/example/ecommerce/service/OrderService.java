package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderItemDTO;
import com.example.ecommerce.dto.OrderResponse;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartItemService cartItemService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userId) {
        //Check if cart exists
        List<CartItems> cartItems = cartItemService.getCart(userId);

        if(cartItems.isEmpty()){
            return Optional.empty();
        }

        //check user Exists
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if(userOpt.isEmpty()){
            return Optional.empty();
        }

        User user = userOpt.get();

        //Calculate Total price
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItems::getPrice)
                .reduce(BigDecimal.ZERO , BigDecimal::add);

        //create order
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItems> orderItems = cartItems.stream()
                .map(items -> new OrderItems(
                        null,
                        items.getProduct(),
                        items.getQuantity(),
                        items.getPrice(),
                        order
                ))
                .toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);

        //Clear Cart
        cartItemService.clearCart(userId);
        return Optional.of(napToOrderResponse(savedOrder));
    }

    private OrderResponse napToOrderResponse(Order savedOrder) {
        return new OrderResponse(
        savedOrder.getId(),
        savedOrder.getTotalAmount(),
        savedOrder.getStatus(),
        savedOrder.getItems().stream()
                .map(orderItems -> new OrderItemDTO(
                        orderItems.getId(),
                        orderItems.getProduct().getId(),
                        orderItems.getQuantity(),
                        orderItems.getPrice(),
                        orderItems.getPrice().multiply(new BigDecimal(orderItems.getQuantity()))
                ))
                .toList(),
                savedOrder.getCreatedAt()
        );
    }
}

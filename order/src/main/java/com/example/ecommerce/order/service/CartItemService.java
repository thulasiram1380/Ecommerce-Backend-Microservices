package com.example.ecommerce.order.service;

import com.example.ecommerce.order.clients.ProductServiceClients;
import com.example.ecommerce.order.clients.UserServiceClient;
import com.example.ecommerce.order.dto.CartItemRequest;
import com.example.ecommerce.order.dto.ProductResponse;
import com.example.ecommerce.order.dto.UserResponse;
import com.example.ecommerce.order.model.CartItems;
import com.example.ecommerce.order.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CartItemService {

    private final CartItemRepository cartItemRepository;
    private final ProductServiceClients productServiceClients;
    private final UserServiceClient userServiceClient;

    public boolean addToCart(String userId, CartItemRequest cartRequest) {

        ProductResponse productResponse = productServiceClients.getProductDetails(cartRequest.getProductId());
        if(productResponse == null || productResponse.getStockQuantity() < cartRequest.getQuantity())
            return false;

        UserResponse userResponse = userServiceClient.getUserDetails(userId);
        if(userResponse == null)
            return false;

        CartItems existingCartItem =
                cartItemRepository.findByUserIdAndProductId(
                        userId,
                        cartRequest.getProductId()
                );

        if (existingCartItem != null) {

            existingCartItem.setQuantity(
                    existingCartItem.getQuantity() + cartRequest.getQuantity()
            );

            existingCartItem.setPrice(
                    BigDecimal.valueOf(1000000.0000)
            );

            cartItemRepository.save(existingCartItem);

        } else {

            CartItems cartItems = new CartItems();
            cartItems.setUserId(userId);
            cartItems.setProductId(cartRequest.getProductId());
            cartItems.setQuantity(cartRequest.getQuantity());
            cartItems.setPrice(
                    BigDecimal.valueOf(100000)
            );

            cartItemRepository.save(cartItems);
        }

        return true;
    }

    public boolean deleteItemFromCart(String userId, String productId) {

        CartItems cartItems =
                cartItemRepository.findByUserIdAndProductId(userId, productId);

        if (cartItems != null) {
            cartItemRepository.delete(cartItems);
            return true;
        }

        return false;
    }

    public List<CartItems> getCart(String userId) {
        return cartItemRepository.findByUserId(userId);
    }

    public void clearCart(String userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
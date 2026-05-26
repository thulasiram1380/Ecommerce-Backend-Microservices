package com.example.ecommerce.service;


import com.example.ecommerce.dto.CartItemRequest;
import com.example.ecommerce.model.CartItems;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CartItemRepository;

import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

import static org.springframework.data.util.ClassUtils.ifPresent;

@Service
@RequiredArgsConstructor
@Transactional
public class CartItemService {
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    public boolean addToCart(String userId, CartItemRequest cartRequest) {
       Optional<Product> productOpt = productRepository.findById(cartRequest.getProductId());

       if(productOpt.isEmpty())
           return false;

       Product product = productOpt.get();
       if(product.getStockQuantity() < cartRequest.getQuantity()){
           return false;
       }

       Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

        if(userOpt.isEmpty())
            return false;

        User user = userOpt.get();
        CartItems existingCartItem = cartItemRepository.findByUserAndProduct(user , product);

        if(existingCartItem != null){
            existingCartItem.setQuantity(existingCartItem.getQuantity() + cartRequest.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        }else{
            CartItems cartItems = new CartItems();
            cartItems.setUser(user);
            cartItems.setProduct(product);
            cartItems.setQuantity(cartRequest.getQuantity());
            cartItems.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartRequest.getQuantity())));
            cartItemRepository.save(cartItems);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

        if(productOpt.isPresent() && userOpt.isPresent()){
            cartItemRepository.deleteByUserAndProduct(userOpt.get() , productOpt.get());
            return true;
        }
        return false;
    }

    public List<CartItems> getCart(String userId) {
            return cartItemRepository.findById(Long.valueOf(userId))
                    .map(cartItem -> cartItemRepository.findByUser(cartItem.getUser()))
                    .orElseGet(List::of);
    }

    public void clearCart(String userId) {
        userRepository.findById(Long.valueOf(userId)).ifPresent(
                cartItemRepository::deleteByUser
        );
    }
}

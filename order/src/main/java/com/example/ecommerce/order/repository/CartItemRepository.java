package com.example.ecommerce.order.repository;


import com.example.ecommerce.order.model.CartItems;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItems , Long> {
    com.example.ecommerce.order.model.CartItems findByUserIdAndProductId(String  userId, String productId);


    void deleteByUserIdAndProductId(String  userId, String productId);

     List<CartItems> findByUserId(String userId);

    void deleteByUserId(String userId);
}

package com.example.ecommerce.repository;


import com.example.ecommerce.model.CartItems;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItems , Long> {
    CartItems findByUserAndProduct(User user, Product product);


    void deleteByUserAndProduct(User user, Product product);

     List<CartItems> findByUser(User user);

    void deleteByUser(Object user);
}

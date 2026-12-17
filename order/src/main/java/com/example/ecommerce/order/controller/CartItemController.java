package com.example.ecommerce.order.controller;

import com.example.ecommerce.order.dto.CartItemRequest;
import com.example.ecommerce.order.model.CartItems;
import com.example.ecommerce.order.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartItemController {

    public final CartItemService cartItemService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId ,
            @RequestBody CartItemRequest cartRequest){
            if(!cartItemService.addToCart(userId , cartRequest)){
                return ResponseEntity.badRequest().body("Product Out Of Stock or User Not Found");
            }
            return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Successfully Added");
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<String> deleteFromCart(@RequestHeader("X-User-ID") String userId ,
                                               @PathVariable String productId){

        boolean result = cartItemService.deleteItemFromCart(userId , productId);

        return result ? ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully") :
                        ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItems>> getUser(@RequestHeader("X-User-ID") String userId){
        return ResponseEntity.ok(cartItemService.getCart(userId));
    }
}

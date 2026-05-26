package com.example.ecommerce.controller;

import com.example.ecommerce.dto.UserRequest;
import com.example.ecommerce.dto.UserResponse;
import com.example.ecommerce.model.User;
import com.example.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor

@RequestMapping("api/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser(){
        return new ResponseEntity<>(userService.getAllUser() , HttpStatus.OK);
    }

    @GetMapping("/{id}")
    //@RequestMapping(value = "/{id}" , method = RequestMethod.GET)
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
//        User user = userService.getUser(id);
//        if(user == null)
//            return ResponseEntity.notFound().build();
//        return ResponseEntity.ok(user);

        return userService.getUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return ResponseEntity.ok("User Added Successfully");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> createUser(@PathVariable Long id , @RequestBody UserRequest UpdateUserRequest){
        if(userService.updateUser(id , UpdateUserRequest))
            return ResponseEntity.ok("Successfully updated");

        return ResponseEntity.notFound().build();
    }
}

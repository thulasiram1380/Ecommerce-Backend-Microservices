package com.example.ecommerce.dto;

import com.example.ecommerce.model.UserRole;
import lombok.Data;

@Data
public class UserResponse {

    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;
}

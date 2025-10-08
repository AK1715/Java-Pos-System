package com.ak.payload.response;

import com.ak.payload.dto.UserDTO;
import lombok.Data;

@Data
public class AuthResponse {

    private String jwt;
    private  String message;
    private UserDTO user;
}

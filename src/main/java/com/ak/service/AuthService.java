package com.ak.service;

import com.ak.exceptions.UserException;
import com.ak.payload.dto.UserDTO;
import com.ak.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDTO userDto) throws UserException;
    AuthResponse login(UserDTO userDto) throws UserException;
}

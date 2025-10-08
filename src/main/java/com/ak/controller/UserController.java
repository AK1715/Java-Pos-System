package com.ak.controller;

import com.ak.exceptions.UserException;
import com.ak.mapper.UserMapper;
import com.ak.modal.User;
import com.ak.payload.dto.UserDTO;
import com.ak.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserDTO> getUserProfile(@RequestHeader("Authorization") String jwtHeader) throws UserException {
        if (jwtHeader == null || !jwtHeader.startsWith("Bearer ")) {
            throw new UserException("JWT not provided or is malformed");
        }
        String jwt = jwtHeader.substring(7).trim(); // Remove "Bearer " and trim whitespace
        User user = userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(
            @RequestHeader("Authorization") String jwt,
            @PathVariable Long id
    ) throws UserException, Exception {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

}

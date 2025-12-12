package com.bigocode.hotel_management.controller;

import com.bigocode.hotel_management.dto.LoginRequest;
import com.bigocode.hotel_management.dto.Response;
import com.bigocode.hotel_management.entity.User;
import com.bigocode.hotel_management.service.Interface.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IUserService iUserService;

    @PostMapping("/register")
    public ResponseEntity<Response> resister(@RequestBody User user){
        Response response = iUserService.register(user);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<Response> login(@RequestBody LoginRequest loginRequest){
        Response response = iUserService.login(loginRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}

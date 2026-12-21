package com.internship.governanceservice.controller;

import com.internship.governanceservice.dto.request.UserLoginRequest;
import com.internship.governanceservice.dto.request.UserRegisterRequest;
import com.internship.governanceservice.dto.response.LoginAuthResponse;
import com.internship.governanceservice.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginAuthResponse> login(@RequestBody UserLoginRequest loginRequest) {

        LoginAuthResponse user =  userService.login(loginRequest);
        return ResponseEntity.ok(user);
    }


    @PostMapping
    public String register(@RequestBody UserRegisterRequest userRegisterRequest) {
        userService.register(userRegisterRequest);
        return "registration success";
    }

}

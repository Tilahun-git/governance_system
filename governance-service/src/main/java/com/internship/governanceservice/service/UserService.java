package com.internship.governanceservice.service;

import com.internship.governanceservice.dto.request.UserLoginRequest;
import com.internship.governanceservice.dto.request.UserRegisterRequest;
import com.internship.governanceservice.dto.response.LoginAuthResponse;
import com.internship.governanceservice.entity.User;

import java.util.List;

public interface UserService {


    public void register(UserRegisterRequest userRegisterRequest);

    public LoginAuthResponse login(UserLoginRequest loginRequest);


    User findById(Long id);

    List<User> getAllUsers();
}

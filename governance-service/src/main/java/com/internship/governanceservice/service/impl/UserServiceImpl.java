package com.internship.governanceservice.service.impl;

import com.internship.governanceservice.dto.request.UserLoginRequest;
import com.internship.governanceservice.dto.request.UserRegisterRequest;
import com.internship.governanceservice.dto.response.LoginAuthResponse;
import com.internship.governanceservice.entity.User;
import com.internship.governanceservice.repository.UserRepository;
import com.internship.governanceservice.service.UserService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;

    @Override
    public void register(UserRegisterRequest userRegisterRequest) {
        User user = new User();
        user.setUsername(userRegisterRequest.getUsername());
        user.setPassword(userRegisterRequest.getPassword());
        user.setEmail(userRegisterRequest.getEmail());
        user.setRole("USER");
        userRepository.save(user);
    }

    @Override
    public LoginAuthResponse login(UserLoginRequest loginRequest) {

//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Authentication authentication = authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        ));

        LoginAuthResponse response = new LoginAuthResponse();
        response.setUsername(authentication.getName());
        return response;    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

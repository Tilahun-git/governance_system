package com.internship.governanceservice.dto.request;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UserRegisterRequest {
    private String username;
    private String email;
    private String password;
}
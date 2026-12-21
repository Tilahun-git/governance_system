package com.internship.governanceservice.dto.response;


import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LoginAuthResponse {
    private String token;
    private String username;
    private String message;
}
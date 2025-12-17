package com.leadSarv.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private String token;
    private String tokenType;
    private Long expiresIn;
    private UserResponse user;

    public LoginResponse(String token, UserResponse user) {
        this.token = token;
        this.tokenType = "Bearer";
        this.expiresIn = 86400000L; // 24 hours in milliseconds
        this.user = user;
    }
}

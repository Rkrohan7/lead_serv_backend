package com.leadSarv.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserBasicResponse {

    private Long id;
    private String fullName;
    private String username;
    private String email;
}

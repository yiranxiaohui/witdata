package com.witdata.common.domain.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ToString
public class LoginRequest {
    private String username;
    private String password;
    private Captcha captcha;
}

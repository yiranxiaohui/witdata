package com.witdata.common.domain.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@ToString
public class LoginRequestDto {
    private String username;
    private String password;
    private CaptchaDto captchaDto;
}

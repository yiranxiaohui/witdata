package com.witdata.common.domain.dto;

import lombok.*;

/**
 * DATETIME: 2023/12/23 16:43
 * USER: admin
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginResponseDto {
    private String accessToken;
    private String tokenType;
    private String refreshToken;
    private String expires;
}

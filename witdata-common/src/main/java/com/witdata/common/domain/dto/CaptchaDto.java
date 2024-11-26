package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaptchaDto {
    /**
     * 验证码key
     */
    private String captchaKey;

    /**
     * 验证码code
     */
    private String captchaCode;

    /**
     * 验证码base64
     */
    private String captchaBase64;
}

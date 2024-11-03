package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Captcha {
    private String captchaKey;//验证码key
    private String captchaCode;//验证码code
    private String captchaBase64;//验证码base64
}

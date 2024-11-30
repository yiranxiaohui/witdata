package com.witdata.common.domain.req;

import com.witdata.common.domain.dto.CaptchaDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RegisterRequest {

    private String nickname;

    private String username;

    private String password;

    private String email;

    private String phone;

    private CaptchaDto captchaDto;

}

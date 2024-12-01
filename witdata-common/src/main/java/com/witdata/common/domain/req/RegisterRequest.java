package com.witdata.common.domain.req;

import com.witdata.common.domain.dto.CaptchaDto;
import com.witdata.common.domain.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RegisterRequest {

    public UserDto user;

    public CaptchaDto captcha;

}

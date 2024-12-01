package com.witdata.common.domain.res;

import com.witdata.common.domain.dto.TokenDto;
import lombok.Data;

@Data
public class LoginResponse {

    private TokenDto token;

}

package com.witdata.common.service.community;

public interface MemberService {


    long getState(Long id);

    boolean checkWhetherToJoin(Long id);
}

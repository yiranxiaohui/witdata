package com.witdata.common.domain.enums;

public enum ActiveStatus {
    ACTIVE(0),
    INACTIVE(1);

    private int code;

    private ActiveStatus(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

package com.witdata.common.domain.enums;

public enum isAllow {
    ALLOW(0),
    NOT_ALLOW(1);

    private int code;

    private isAllow(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
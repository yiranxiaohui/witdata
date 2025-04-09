package com.witdata.common.domain.enums.classroom;

public enum Term {
    UP(0),
    DOWN(1);

    private int code;

    private Term(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

package com.witdata.common.domain.enums.classroom;

public enum SubjectsType {
    EXAM(0) ,
    HOMEWORK(1);

    private int code;

    SubjectsType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

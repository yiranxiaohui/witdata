package com.witdata.common.domain;

import lombok.Getter;

@Getter
public enum InstanceHandle {
    CREATE_CONTAINER("/create/container");

    private final String path;

    InstanceHandle(String path) {
        this.path = path;
    }
}

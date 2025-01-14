package com.witdata.rabbit.domain;

import lombok.Getter;

@Getter
public enum Handle {
    GetContainerList,
    CreateContainer,
    StartContainer,
    StopContainer,
    RemoveContainer,
    GetImageList,
    CreateImage,
    RegisterInstance,
    Other,
    RemoveImage,
    Heartbeat
}


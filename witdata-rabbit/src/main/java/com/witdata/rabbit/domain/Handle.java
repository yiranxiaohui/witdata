package com.witdata.rabbit.domain;

import lombok.Getter;

@Getter
public enum Handle {
    GetContainerList,
    CreateContainer,
    StartContainer,
    StopContainer,
    GetContainerStatus,
    RemoveContainer,
    GetImageList,
    CreateImage,
    RemoveImage,
    PullImage,
    CreateExecute,
    RegisterInstance,
    Other,
    StartExecute,
    RunCommand,
    Heartbeat,
    StopExecute, RemoveExecute,
}


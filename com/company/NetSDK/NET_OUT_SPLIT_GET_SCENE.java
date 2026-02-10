package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SPLIT_GET_SCENE implements Serializable {
    private static final long serialVersionUID = 1;
    public SDK_SPLIT_SCENE stuScene;

    public NET_OUT_SPLIT_GET_SCENE(int i) {
        this(i, 0);
    }

    public NET_OUT_SPLIT_GET_SCENE(int i, int i2) {
        this.stuScene = new SDK_SPLIT_SCENE(i, i2);
    }
}
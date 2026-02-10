package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_COAXIAL_SENSOR_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRetCount;
    public NET_COAXIAL_SENSOR_INFO[] stSensorInfo = new NET_COAXIAL_SENSOR_INFO[256];

    public NET_OUT_GET_COAXIAL_SENSOR_INFO() {
        for (int i = 0; i < 256; i++) {
            this.stSensorInfo[i] = new NET_COAXIAL_SENSOR_INFO();
        }
    }
}
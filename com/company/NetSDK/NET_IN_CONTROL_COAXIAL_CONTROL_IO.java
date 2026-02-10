package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_CONTROL_COAXIAL_CONTROL_IO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nInfoCount;
    public NET_COAXIAL_CONTROL_IO_INFO[] stInfo = new NET_COAXIAL_CONTROL_IO_INFO[8];

    public NET_IN_CONTROL_COAXIAL_CONTROL_IO() {
        for (int i = 0; i < 8; i++) {
            this.stInfo[i] = new NET_COAXIAL_CONTROL_IO_INFO();
        }
    }
}
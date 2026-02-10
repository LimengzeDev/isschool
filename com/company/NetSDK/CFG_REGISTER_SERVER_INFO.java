package com.company.NetSDK;

import java.io.Serializable;

public class CFG_REGISTER_SERVER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEnable;
    public int nServersNum;
    public byte[] szDeviceID = new byte[256];
    public CFG_SERVER_INFO[] stuServers = new CFG_SERVER_INFO[10];

    public CFG_REGISTER_SERVER_INFO() {
        for (int i = 0; i < 10; i++) {
            this.stuServers[i] = new CFG_SERVER_INFO();
        }
    }
}
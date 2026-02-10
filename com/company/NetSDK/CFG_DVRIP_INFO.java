package com.company.NetSDK;

import java.io.Serializable;

public class CFG_DVRIP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bMCASTEnable;
    public int emStreamPolicy;
    public int nMCASTPort;
    public int nMaxConnections;
    public int nRegistersNum;
    public int nSSLPort;
    public int nTcpPort;
    public int nUDPPort;
    public byte[] szMCASTAddress = new byte[256];
    public CFG_REGISTER_SERVER_INFO[] stuRegisters = new CFG_REGISTER_SERVER_INFO[10];

    public CFG_DVRIP_INFO() {
        for (int i = 0; i < 10; i++) {
            this.stuRegisters[i] = new CFG_REGISTER_SERVER_INFO();
        }
    }
}
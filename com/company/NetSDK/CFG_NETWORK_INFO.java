package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NETWORK_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nInterfaceNum;
    public byte[] szHostName = new byte[128];
    public byte[] szDomain = new byte[128];
    public byte[] szDefInterface = new byte[128];
    public CFG_NETWORK_INTERFACE[] stuInterfaces = new CFG_NETWORK_INTERFACE[32];

    public CFG_NETWORK_INFO() {
        int i = 0;
        while (true) {
            CFG_NETWORK_INTERFACE[] cfg_network_interfaceArr = this.stuInterfaces;
            if (i >= cfg_network_interfaceArr.length) {
                return;
            }
            cfg_network_interfaceArr[i] = new CFG_NETWORK_INTERFACE();
            i++;
        }
    }
}
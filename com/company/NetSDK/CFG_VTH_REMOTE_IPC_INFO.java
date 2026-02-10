package com.company.NetSDK;

import java.io.Serializable;

public class CFG_VTH_REMOTE_IPC_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nRemoteIPCNum;
    public CFG_REMOTE_IPC_INFO[] stuCfgRemoteIpcInfo = new CFG_REMOTE_IPC_INFO[64];

    public CFG_VTH_REMOTE_IPC_INFO() {
        for (int i = 0; i < 64; i++) {
            this.stuCfgRemoteIpcInfo[i] = new CFG_REMOTE_IPC_INFO();
        }
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_SMART_LOCK_REGISTER_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nReturnCount;
    public int nTotalCount;
    public NET_SMART_LOCK_REGISTER_INFO[] stuRegisterInfo = new NET_SMART_LOCK_REGISTER_INFO[32];

    public NET_OUT_GET_SMART_LOCK_REGISTER_INFO() {
        int i = 0;
        while (true) {
            NET_SMART_LOCK_REGISTER_INFO[] net_smart_lock_register_infoArr = this.stuRegisterInfo;
            if (i >= net_smart_lock_register_infoArr.length) {
                return;
            }
            net_smart_lock_register_infoArr[i] = new NET_SMART_LOCK_REGISTER_INFO();
            i++;
        }
    }
}
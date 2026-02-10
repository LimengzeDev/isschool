package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_ALARMMODE implements Serializable {
    private static final long serialVersionUID = 1;
    public int nArmModeRet;
    public NET_ARMMODE_INFO[] stuArmMode = new NET_ARMMODE_INFO[8];

    public NET_OUT_GET_ALARMMODE() {
        int i = 0;
        while (true) {
            NET_ARMMODE_INFO[] net_armmode_infoArr = this.stuArmMode;
            if (i >= net_armmode_infoArr.length) {
                return;
            }
            net_armmode_infoArr[i] = new NET_ARMMODE_INFO();
            i++;
        }
    }
}
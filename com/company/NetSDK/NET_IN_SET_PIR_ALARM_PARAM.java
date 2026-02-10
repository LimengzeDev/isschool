package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_SET_PIR_ALARM_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public int nPirAlarmNum;
    public NET_PIR_ALARM_INFO stPirAlarmInfo = new NET_PIR_ALARM_INFO();
    public NET_PIR_ALARM_INFO[] stPirAlarmInfoEx = new NET_PIR_ALARM_INFO[10];

    public NET_IN_SET_PIR_ALARM_PARAM() {
        int i = 0;
        while (true) {
            NET_PIR_ALARM_INFO[] net_pir_alarm_infoArr = this.stPirAlarmInfoEx;
            if (i >= net_pir_alarm_infoArr.length) {
                return;
            }
            net_pir_alarm_infoArr[i] = new NET_PIR_ALARM_INFO();
            i++;
        }
    }
}
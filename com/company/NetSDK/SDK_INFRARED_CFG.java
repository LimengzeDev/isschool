package com.company.NetSDK;

import java.io.Serializable;

public class SDK_INFRARED_CFG implements Serializable {
    private static final long serialVersionUID = 1;
    public byte bAlarmInNum;
    public byte bAlarmOutNum;
    public byte bRobotNum;
    public SDK_WI_CONFIG_ALARM_OUT[] AlarmOutAddr = new SDK_WI_CONFIG_ALARM_OUT[16];
    public SDK_WI_CONFIG_ROBOT[] RobotAddr = new SDK_WI_CONFIG_ROBOT[16];
    public SDK_INFRARED_INFO[] InfraredAlarm = new SDK_INFRARED_INFO[16];

    public SDK_INFRARED_CFG() {
        for (int i = 0; i < 16; i++) {
            this.AlarmOutAddr[i] = new SDK_WI_CONFIG_ALARM_OUT();
            this.RobotAddr[i] = new SDK_WI_CONFIG_ROBOT();
            this.InfraredAlarm[i] = new SDK_INFRARED_INFO();
        }
    }
}
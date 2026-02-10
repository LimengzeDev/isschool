package com.company.NetSDK;

import androidx.core.view.PointerIconCompat;
import java.io.Serializable;

public class ALARM_COAXIAL_ALARM_LOCAL_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSenseType;
    public int nAction;
    public int nAlarmChannel;
    public int nChannelID;
    public NET_TIME_EX UTC = new NET_TIME_EX();
    public char[] szName = new char[64];
    public byte[] byReserved = new byte[PointerIconCompat.TYPE_GRAB];
}
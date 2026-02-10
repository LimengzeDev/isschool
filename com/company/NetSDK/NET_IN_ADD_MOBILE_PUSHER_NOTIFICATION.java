package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_IN_ADD_MOBILE_PUSHER_NOTIFICATION implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bIsTimeEnable;
    public boolean bUserEx;
    public int emPushGatewayType;
    public int emServerType;
    public int nAuthServerPort;
    public int nPeriodOfValidity;
    public int nPushServerPort;
    public int nSubScribeNum;
    public NET_SUBSCRIBE_INFO_EX[] pstuSubscribes;
    public byte[] szRegisterID = new byte[256];
    public byte[] szAppID = new byte[256];
    public byte[] szAuthServerAddr = new byte[1024];
    public NET_PUSH_SERVER_INFO_EX stuPushServerMain = new NET_PUSH_SERVER_INFO_EX();
    public byte[] szPushServerAddr = new byte[1024];
    public byte[] szDevName = new byte[64];
    public byte[] szDevID = new byte[64];
    public byte[] szUser = new byte[64];
    public byte[] szCertificate = new byte[FinalVar.MAX_IOS_CERTIFICATE_LEN];
    public byte[] szSecretKey = new byte[512];
    public SDK_TSECT[][] stuAllEventPushTime = (SDK_TSECT[][]) Array.newInstance(SDK_TSECT.class, 7, 6);
    public byte[] szUserEx = new byte[256];

    public NET_IN_ADD_MOBILE_PUSHER_NOTIFICATION(int i) {
        this.nSubScribeNum = i;
        this.pstuSubscribes = new NET_SUBSCRIBE_INFO_EX[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.pstuSubscribes[i2] = new NET_SUBSCRIBE_INFO_EX();
        }
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 6; i4++) {
                this.stuAllEventPushTime[i3][i4] = new SDK_TSECT();
            }
        }
    }
}
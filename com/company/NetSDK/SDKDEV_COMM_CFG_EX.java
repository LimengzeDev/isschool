package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class SDKDEV_COMM_CFG_EX implements Serializable {
    private static final long serialVersionUID = 1;
    public int dw232ComNum;
    public int dw232FuncNameNum;
    public int dwDecProListNum;
    public byte[][] DecProName = (byte[][]) Array.newInstance(byte.class, 100, 16);
    public SDK_485_CFG[] stDecoder = new SDK_485_CFG[16];
    public byte[][] s232FuncName = (byte[][]) Array.newInstance(byte.class, 10, 16);
    public SDK_RS232_CFG[] st232 = new SDK_RS232_CFG[16];

    public SDKDEV_COMM_CFG_EX() {
        for (int i = 0; i < 16; i++) {
            this.stDecoder[i] = new SDK_485_CFG();
        }
        for (int i2 = 0; i2 < 16; i2++) {
            this.st232[i2] = new SDK_RS232_CFG();
        }
    }
}
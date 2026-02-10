package com.hikvision.netsdk;

public class NET_DVR_MATRIX_PASSIVEMODE {
    public byte byReconnectFlag;
    public byte byRequestType;
    public byte byStreamType;
    public U_IN_ADDR struMcastIP = new U_IN_ADDR();
    public short wPassivePort;
    public short wTransProtol;
}
package com.hikvision.netsdk;

public class NET_DVR_QUERY_COUNTRYID_COND extends NET_DVR_ADDR_QUERY_COND {
    public int wCountryID;
    public byte[] szSvrAddr = new byte[64];
    public byte[] szClientVersion = new byte[64];
}
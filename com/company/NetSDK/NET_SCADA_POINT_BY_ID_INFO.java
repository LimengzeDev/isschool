package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_POINT_BY_ID_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int emType;
    public float fMeasureVal;
    public float fSetupVal;
    public int nMeasuredVal;
    public int nSetupVal;
    public int nStatus;
    public byte[] szID = new byte[64];
    public NET_TIME stuTime = new NET_TIME();

    public String toString() {
        return "emType=" + this.emType + "\n, szID=" + new String(this.szID).trim() + "\n, nMeasuredVal=" + this.nMeasuredVal + "\n, fMeasureVal=" + this.fMeasureVal + "\n, nSetupVal=" + this.nSetupVal + "\n, fSetupVal=" + this.fSetupVal + "\n, nStatus=" + this.nStatus + "\n, stuTime=" + this.stuTime.toString();
    }
}
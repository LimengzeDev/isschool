package com.company.NetSDK;

import java.io.Serializable;

public class NET_SCADA_CONTROLLER_SITE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int nPort;
    public byte[] szIPAddress = new byte[64];
    public byte[] szDevName = new byte[64];
    public byte[] szDeviceID = new byte[32];

    public String toString() {
        return "szIPAddress=" + new String(this.szIPAddress).trim() + "\nszDevName=" + new String(this.szDevName).trim() + "\nnPort=" + this.nPort + "\nszDeviceID=" + new String(this.szDeviceID).trim();
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_MODIFY_REMOTEDEVICE_PASSWORD implements Serializable {
    private static final long serialVersionUID = 1;
    public int nChannel;
    public byte[] szUserName = new byte[128];
    public byte[] szNewPassword = new byte[128];
    public byte[] szOldPassword = new byte[128];
}
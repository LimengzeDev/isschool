package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_LOGIN_POLICY_PARAM implements Serializable {
    private static final long serialVersionUID = 1;
    public int emSpecCap;
    public int nDevicePort;
    public int nLoginPolicyFlag;
    public int nPlayBackPolicyFlag;
    public int nPlayPolicyFlag;
    public String szDeviceIp;
    public String szPassword;
    public String szUserName;
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_POST_LOGIN_TASK implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bHighLevelSecurity;
    public CB_fPostLoginTask cbLogin;
    public int emConfigType;
    public int emSpecCap;
    public int nPort;
    public String szIp;
    public String szName;
    public String szPwd;
}
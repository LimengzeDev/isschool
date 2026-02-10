package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_REST_WEB_PWD implements Serializable {
    private static final long serialVersionUID = 1;
    public byte[] szWebUser = new byte[128];
    public byte[] szWebPwd = new byte[128];
}
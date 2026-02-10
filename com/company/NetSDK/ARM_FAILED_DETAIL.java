package com.company.NetSDK;

import java.io.Serializable;

public class ARM_FAILED_DETAIL implements Serializable {
    private static final long serialVersionUID = 1;
    public int[] arrAlarmSource = new int[72];
    public int nAlarmSourceRet;
    public int nArea;
}
package com.company.NetSDK;

import java.io.Serializable;

public class USER_GROUP_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwID;
    public int dwRightNum;
    public char[] name = new char[8];
    public int[] rights = new int[100];
    public char[] memo = new char[32];
}
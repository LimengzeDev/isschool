package com.company.NetSDK;

import java.io.Serializable;

public class USER_MANAGE_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwGroupNum;
    public int dwRightNum;
    public int dwSpecial;
    public int dwUserNum;
    public OPR_RIGHT[] rightList = new OPR_RIGHT[100];
    public USER_GROUP_INFO[] groupList = new USER_GROUP_INFO[20];
    public USER_INFO[] userList = new USER_INFO[200];

    public USER_MANAGE_INFO() {
        for (int i = 0; i < 100; i++) {
            this.rightList[i] = new OPR_RIGHT();
        }
        for (int i2 = 0; i2 < 20; i2++) {
            this.groupList[i2] = new USER_GROUP_INFO();
        }
        for (int i3 = 0; i3 < 200; i3++) {
            this.userList[i3] = new USER_INFO();
        }
    }
}
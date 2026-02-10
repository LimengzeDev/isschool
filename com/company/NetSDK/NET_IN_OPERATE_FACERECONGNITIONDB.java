package com.company.NetSDK;

import java.io.Serializable;

public class NET_IN_OPERATE_FACERECONGNITIONDB implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bUsePersonInfoEx;
    public int emOperateType;
    public String pBuffer;
    public FACERECOGNITION_PERSON_INFO stPersonInfo = new FACERECOGNITION_PERSON_INFO();
    public FACERECOGNITION_PERSON_INFOEX stPersonInfoEx = new FACERECOGNITION_PERSON_INFOEX();
    public NET_UID_CHAR[] stuUIDs;

    public NET_IN_OPERATE_FACERECONGNITIONDB() {
    }

    public NET_IN_OPERATE_FACERECONGNITIONDB(int i) {
        this.stuUIDs = new NET_UID_CHAR[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.stuUIDs[i2] = new NET_UID_CHAR();
        }
    }
}
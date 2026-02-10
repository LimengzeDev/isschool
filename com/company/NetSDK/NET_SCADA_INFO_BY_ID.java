package com.company.NetSDK;

import java.io.Serializable;
import java.lang.reflect.Array;

public class NET_SCADA_INFO_BY_ID implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bIsHandle;
    public int nIDs;
    public int nMaxCount;
    public int nRetCount;
    public NET_SCADA_POINT_BY_ID_INFO[] pstuInfo;
    public byte[][] szIDs;
    public byte[] szSensorID;

    public NET_SCADA_INFO_BY_ID() {
        this.szSensorID = new byte[64];
        this.szIDs = (byte[][]) Array.newInstance(byte.class, 128, 64);
        this.nMaxCount = 1;
        this.pstuInfo = r0;
        NET_SCADA_POINT_BY_ID_INFO[] net_scada_point_by_id_infoArr = {new NET_SCADA_POINT_BY_ID_INFO()};
    }

    public NET_SCADA_INFO_BY_ID(int i) {
        this.szSensorID = new byte[64];
        this.szIDs = (byte[][]) Array.newInstance(byte.class, 128, 64);
        if (i > 0) {
            this.nMaxCount = i;
            this.pstuInfo = new NET_SCADA_POINT_BY_ID_INFO[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.pstuInfo[i2] = new NET_SCADA_POINT_BY_ID_INFO();
            }
            return;
        }
        this.nMaxCount = 1;
        this.pstuInfo = r4;
        NET_SCADA_POINT_BY_ID_INFO[] net_scada_point_by_id_infoArr = {new NET_SCADA_POINT_BY_ID_INFO()};
    }
}
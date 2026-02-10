package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_SCADA_DO_FIND implements Serializable {
    private static final long serialVersionUID = 1;
    public int nMaxNum;
    public int nRetNum;
    public NET_SCADA_POINT_BY_ID_INFO[] pstuInfo;

    public NET_OUT_SCADA_DO_FIND() {
        this.nMaxNum = 1;
        this.pstuInfo = r0;
        NET_SCADA_POINT_BY_ID_INFO[] net_scada_point_by_id_infoArr = {new NET_SCADA_POINT_BY_ID_INFO()};
    }

    public NET_OUT_SCADA_DO_FIND(int i) {
        if (i > 0) {
            this.nMaxNum = i;
            this.pstuInfo = new NET_SCADA_POINT_BY_ID_INFO[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.pstuInfo[i2] = new NET_SCADA_POINT_BY_ID_INFO();
            }
            return;
        }
        this.nMaxNum = 1;
        this.pstuInfo = r4;
        NET_SCADA_POINT_BY_ID_INFO[] net_scada_point_by_id_infoArr = {new NET_SCADA_POINT_BY_ID_INFO()};
    }
}
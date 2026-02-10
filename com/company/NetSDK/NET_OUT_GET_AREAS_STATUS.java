package com.company.NetSDK;

import java.io.Serializable;

public class NET_OUT_GET_AREAS_STATUS implements Serializable {
    private static final long serialVersionUID = 1;
    public int nAreaRet;
    public NET_AREA_STATUS[] stuAreaStatus = new NET_AREA_STATUS[8];

    public NET_OUT_GET_AREAS_STATUS() {
        int i = 0;
        while (true) {
            NET_AREA_STATUS[] net_area_statusArr = this.stuAreaStatus;
            if (i >= net_area_statusArr.length) {
                return;
            }
            net_area_statusArr[i] = new NET_AREA_STATUS();
            i++;
        }
    }
}
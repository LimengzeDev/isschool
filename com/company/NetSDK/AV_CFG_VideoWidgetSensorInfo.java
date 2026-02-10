package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_VideoWidgetSensorInfo implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEncodeBlend;
    public boolean bPreviewBlend;
    public int nDescriptionNum;
    public AV_CFG_Rect stuRect = new AV_CFG_Rect();
    public AV_CFG_VideoWidgetSensorInfo_Description[] stuDescription = new AV_CFG_VideoWidgetSensorInfo_Description[4];

    public AV_CFG_VideoWidgetSensorInfo() {
        for (int i = 0; i < 4; i++) {
            this.stuDescription[i] = new AV_CFG_VideoWidgetSensorInfo_Description();
        }
    }
}
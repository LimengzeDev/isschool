package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_VideoWidget implements Serializable {
    private static final long serialVersionUID = 1;
    public double fFontSizeScale;
    public int nConverNum;
    public int nCustomTitleNum;
    public int nFontSize;
    public int nFontSizeExtra1;
    public int nFontSizeExtra2;
    public int nFontSizeExtra3;
    public int nFontSizeMergeSnapshot;
    public int nFontSizeSnapshot;
    public int nSensorInfo;
    public AV_CFG_VideoWidgetChannelTitle stuChannelTitle = new AV_CFG_VideoWidgetChannelTitle();
    public AV_CFG_VideoWidgetTimeTitle stuTimeTitle = new AV_CFG_VideoWidgetTimeTitle();
    public AV_CFG_VideoWidgetCover[] stuCovers = new AV_CFG_VideoWidgetCover[16];
    public AV_CFG_VideoWidgetCustomTitle[] stuCustomTitle = new AV_CFG_VideoWidgetCustomTitle[8];
    public AV_CFG_VideoWidgetSensorInfo[] stuSensorInfo = new AV_CFG_VideoWidgetSensorInfo[2];

    public AV_CFG_VideoWidget() {
        for (int i = 0; i < 16; i++) {
            this.stuCovers[i] = new AV_CFG_VideoWidgetCover();
        }
        for (int i2 = 0; i2 < 8; i2++) {
            this.stuCustomTitle[i2] = new AV_CFG_VideoWidgetCustomTitle();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            this.stuSensorInfo[i3] = new AV_CFG_VideoWidgetSensorInfo();
        }
    }
}
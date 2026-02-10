package com.company.NetSDK;

import java.io.Serializable;

public class AV_CFG_VideoWidgetTimeTitle implements Serializable {
    private static final long serialVersionUID = 1;
    public boolean bEncodeBlend;
    public boolean bEncodeBlendExtra1;
    public boolean bEncodeBlendExtra2;
    public boolean bEncodeBlendExtra3;
    public boolean bEncodeBlendSnapshot;
    public boolean bPreviewBlend;
    public boolean bShowWeek;
    public AV_CFG_Color stuFrontColor = new AV_CFG_Color();
    public AV_CFG_Color stuBackColor = new AV_CFG_Color();
    public AV_CFG_Rect stuRect = new AV_CFG_Rect();
}
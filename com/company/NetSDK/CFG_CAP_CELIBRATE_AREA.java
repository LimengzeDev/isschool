package com.company.NetSDK;

import java.io.Serializable;

public class CFG_CAP_CELIBRATE_AREA implements Serializable {
    private static final long serialVersionUID = 1;
    public byte byMaxHorizontalStaffNum;
    public byte byMaxVerticalStaffNum;
    public byte byMinHorizontalStaffNum;
    public byte byMinVerticalStaffNum;
    public int emType;

    public String toString() {
        return "CFG_CAP_CELIBRATE_AREA{emType=" + this.emType + ", byMaxHorizontalStaffNum=" + ((int) this.byMaxHorizontalStaffNum) + ", byMinHorizontalStaffNum=" + ((int) this.byMinHorizontalStaffNum) + ", byMaxVerticalStaffNum=" + ((int) this.byMaxVerticalStaffNum) + ", byMinVerticalStaffNum=" + ((int) this.byMinVerticalStaffNum) + '}';
    }
}
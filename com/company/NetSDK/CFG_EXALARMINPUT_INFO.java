package com.company.NetSDK;

import java.io.Serializable;

public class CFG_EXALARMINPUT_INFO implements Serializable {
    private static final long serialVersionUID = 1;
    public CFG_ALARMIN_INFO stuAlarmIn = new CFG_ALARMIN_INFO();

    public String toString() {
        return "CFG_EXALARMINPUT_INFO{stuAlarmIn=" + this.stuAlarmIn + '}';
    }
}
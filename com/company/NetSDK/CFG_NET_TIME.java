package com.company.NetSDK;

import java.io.Serializable;

public class CFG_NET_TIME implements Serializable {
    private static final long serialVersionUID = 1;
    public int dwDay;
    public int dwHour;
    public int dwMinute;
    public int dwMonth;
    public int dwSecond;
    public int dwYear;

    public String toString() {
        return this.dwYear + "-" + this.dwMonth + "-" + this.dwDay + " " + this.dwHour + ":" + this.dwMinute + ":" + this.dwSecond;
    }
}
package com.company.NetSDK;

import java.io.Serializable;

public class NET_TIME implements Serializable {
    private static final long serialVersionUID = 1;
    public long dwDay;
    public long dwHour;
    public long dwMinute;
    public long dwMonth;
    public long dwSecond;
    public long dwYear;

    public void setTime(long j, long j2, long j3, long j4, long j5, long j6) {
        this.dwYear = j;
        this.dwMonth = j2;
        this.dwDay = j3;
        this.dwHour = j4;
        this.dwMinute = j5;
        this.dwSecond = j6;
    }

    public String toString() {
        return String.format("%04d-%02d-%02d %02d:%02d:%02d", Long.valueOf(this.dwYear), Long.valueOf(this.dwMonth), Long.valueOf(this.dwDay), Long.valueOf(this.dwHour), Long.valueOf(this.dwMinute), Long.valueOf(this.dwSecond));
    }
}
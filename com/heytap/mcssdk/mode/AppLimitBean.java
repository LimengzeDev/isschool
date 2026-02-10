package com.heytap.mcssdk.mode;

public class AppLimitBean {
    private int count;
    private long lastedTime;

    public AppLimitBean(long j, int i) {
        this.lastedTime = j;
        this.count = i;
    }

    public void setLastedTime(long j) {
        this.lastedTime = j;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public long getLastedTime() {
        return this.lastedTime;
    }

    public int getCount() {
        return this.count;
    }
}
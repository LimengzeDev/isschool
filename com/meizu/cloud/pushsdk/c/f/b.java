package com.meizu.cloud.pushsdk.c.f;

public enum b {
    OFF(0),
    ERROR(1),
    DEBUG(2),
    VERBOSE(3);
    
    private final int e;

    b(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }
}
package com.meizu.cloud.pushsdk.c.b;

public enum a {
    Single(1),
    DefaultGroup(3),
    HeavyGroup(25);
    
    private final int d;

    a(int i) {
        this.d = i;
    }

    public int a() {
        return this.d;
    }
}
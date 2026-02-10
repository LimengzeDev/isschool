package com.xiaomi.push;

public enum gu {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);
    

    /* renamed from: a  reason: collision with other field name */
    private final int f607a;

    gu(int i) {
        this.f607a = i;
    }

    public int a() {
        return this.f607a;
    }

    public static gu a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Init;
            }
            return PackageUnregistered;
        }
        return RegIdExpired;
    }
}
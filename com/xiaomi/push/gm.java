package com.xiaomi.push;

public enum gm {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);
    

    /* renamed from: a  reason: collision with other field name */
    private final int f547a;

    gm(int i) {
        this.f547a = i;
    }

    public int a() {
        return this.f547a;
    }

    public static gm a(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return PLUGIN_CONFIG;
        }
        return MISC_CONFIG;
    }
}
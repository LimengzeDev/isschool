package com.xiaomi.push;

public class y {
    private static int a;

    /* renamed from: a  reason: collision with other field name */
    public static final String f1072a;

    /* renamed from: a  reason: collision with other field name */
    public static boolean f1073a;

    static {
        String str = ab.a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f1072a = str;
        f1073a = false;
        a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            a = 2;
        } else if (str.equalsIgnoreCase("ONEBOX")) {
            a = 3;
        } else {
            a = 1;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m733a() {
        return a == 2;
    }

    public static boolean b() {
        return a == 3;
    }

    public static int a() {
        return a;
    }

    public static void a(int i) {
        a = i;
    }
}
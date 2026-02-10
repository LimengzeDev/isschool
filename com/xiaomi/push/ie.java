package com.xiaomi.push;

public class ie {
    private static int a = Integer.MAX_VALUE;

    public static void a(ib ibVar, byte b) {
        a(ibVar, b, a);
    }

    public static void a(ib ibVar, byte b, int i) {
        if (i <= 0) {
            throw new hv("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b) {
            case 2:
                ibVar.mo578a();
                return;
            case 3:
                ibVar.a();
                return;
            case 4:
                ibVar.mo565a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                ibVar.mo575a();
                return;
            case 8:
                ibVar.mo566a();
                return;
            case 10:
                ibVar.mo567a();
                return;
            case 11:
                ibVar.mo574a();
                return;
            case 12:
                ibVar.mo572a();
                while (true) {
                    hy mo568a = ibVar.mo568a();
                    if (mo568a.a != 0) {
                        a(ibVar, mo568a.a, i - 1);
                        ibVar.g();
                    } else {
                        ibVar.f();
                        return;
                    }
                }
            case 13:
                ia mo570a = ibVar.mo570a();
                while (i2 < mo570a.f866a) {
                    int i3 = i - 1;
                    a(ibVar, mo570a.a, i3);
                    a(ibVar, mo570a.b, i3);
                    i2++;
                }
                ibVar.h();
                return;
            case 14:
                Cif mo571a = ibVar.mo571a();
                while (i2 < mo571a.f867a) {
                    a(ibVar, mo571a.a, i - 1);
                    i2++;
                }
                ibVar.j();
                return;
            case 15:
                hz mo569a = ibVar.mo569a();
                while (i2 < mo569a.f863a) {
                    a(ibVar, mo569a.a, i - 1);
                    i2++;
                }
                ibVar.i();
                return;
        }
    }
}
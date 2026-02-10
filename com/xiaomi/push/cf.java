package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

public final class cf {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private String f217a;

    public int a() {
        return this.a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m192a() {
        return this.f217a;
    }

    public cf(String str, int i) {
        this.f217a = str;
        this.a = i;
    }

    public static cf a(String str, int i) {
        int lastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (lastIndexOf != -1) {
            String substring = str.substring(0, lastIndexOf);
            try {
                int parseInt = Integer.parseInt(str.substring(lastIndexOf + 1));
                if (parseInt > 0) {
                    i = parseInt;
                }
            } catch (NumberFormatException unused) {
            }
            str = substring;
        }
        return new cf(str, i);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static InetSocketAddress m191a(String str, int i) {
        cf a = a(str, i);
        return new InetSocketAddress(a.m192a(), a.a());
    }

    public String toString() {
        if (this.a > 0) {
            return this.f217a + Constants.COLON_SEPARATOR + this.a;
        }
        return this.f217a;
    }
}
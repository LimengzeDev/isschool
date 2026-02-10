package com.xiaomi.push;

public class hy {
    public final byte a;

    /* renamed from: a  reason: collision with other field name */
    public final String f861a;

    /* renamed from: a  reason: collision with other field name */
    public final short f862a;

    public hy() {
        this("", (byte) 0, (short) 0);
    }

    public hy(String str, byte b, short s) {
        this.f861a = str;
        this.a = b;
        this.f862a = s;
    }

    public String toString() {
        return "<TField name:'" + this.f861a + "' type:" + ((int) this.a) + " field-id:" + ((int) this.f862a) + ">";
    }
}
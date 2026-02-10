package com.xiaomi.push;

import java.util.Map;

public class fc implements Cloneable {
    public static String a = "wcc-ml-test10.bj";
    public static String b;

    /* renamed from: a  reason: collision with other field name */
    private int f473a;

    /* renamed from: a  reason: collision with other field name */
    private ff f474a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f475a = fb.f458a;

    /* renamed from: b  reason: collision with other field name */
    private boolean f476b = true;
    private String c;
    private String d;
    private String e;

    /* renamed from: a  reason: collision with other method in class */
    public byte[] mo388a() {
        return null;
    }

    public static final String a() {
        String str = b;
        return str != null ? str : y.m733a() ? "sandbox.xmpush.xiaomi.com" : y.b() ? "10.38.162.35" : "app.chat.xiaomi.net";
    }

    public static final void a(String str) {
        if (y.b()) {
            return;
        }
        b = str;
    }

    public fc(Map<String, Integer> map, int i, String str, ff ffVar) {
        a(map, i, str, ffVar);
    }

    private void a(Map<String, Integer> map, int i, String str, ff ffVar) {
        this.f473a = i;
        this.c = str;
        this.f474a = ffVar;
    }

    public void b(String str) {
        this.e = str;
    }

    public String b() {
        return this.e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public int m386a() {
        return this.f473a;
    }

    public String c() {
        if (this.d == null) {
            this.d = a();
        }
        return this.d;
    }

    public void c(String str) {
        this.d = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m387a() {
        return this.f475a;
    }

    public void a(boolean z) {
        this.f475a = z;
    }
}
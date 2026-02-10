package com.vivo.push.h;

import java.util.ArrayList;

/* compiled from: TestManager.java */
public final class a {
    private static String[] a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test"};
    private ArrayList<String> b;

    /* synthetic */ a(byte b) {
        this();
    }

    public static a a() {
        return C0057a.a;
    }

    /* compiled from: TestManager.java */
    /* renamed from: com.vivo.push.h.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class C0057a {
        private static a a = new a((byte) 0);
    }

    private a() {
        this.b = null;
        this.b = new ArrayList<>();
    }

    public final boolean b() {
        ArrayList<String> arrayList = this.b;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }
}
package com.meizu.cloud.pushsdk.base.b;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.text.TextUtils;

public class d {
    int a;
    long b;
    boolean c;
    Runnable d;
    b e;
    PendingIntent f;
    AlarmManager.OnAlarmListener g;
    String h;
    String i;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class a {
        private long a;
        private boolean b;
        private Runnable c;
        private b d;
        private String e;

        public a a(long j) {
            this.a = j;
            return this;
        }

        public a a(Runnable runnable) {
            this.c = runnable;
            return this;
        }

        public a a(String str) {
            this.e = str;
            return this;
        }

        public a a(boolean z) {
            this.b = z;
            return this;
        }

        public d a() {
            return new d(this.a, this.b, this.d, this.c, this.e);
        }
    }

    d(long j, boolean z, b bVar, Runnable runnable, String str) {
        this.b = j;
        this.c = z;
        this.d = runnable;
        this.e = bVar == null ? c.a() : bVar;
        this.h = str;
    }

    public String toString() {
        if (TextUtils.isEmpty(this.i)) {
            this.i = "Timer{keyword=" + this.h + ", key=" + this.a + ", period=" + this.b + ", wakeup=" + this.c + ", action=" + this.d + ", schedule=" + this.e + '}';
        }
        return this.i;
    }
}
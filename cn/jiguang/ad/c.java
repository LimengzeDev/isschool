package cn.jiguang.ad;

import android.content.Intent;

public class c {
    public String a;
    public String b;
    public int c;
    public String d;
    public Intent e;
    public Intent f;
    public String h;
    public String i;
    public int j;
    public int g = 0;
    public int k = 0;

    public c() {
    }

    public c(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.a;
        String str2 = ((c) obj).a;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public String toString() {
        return "JWakeTargetInfo{packageName='" + this.a + "', serviceName='" + this.b + "', targetVersion=" + this.c + ", providerAuthority='" + this.d + "', activityIntent=" + this.e + ", activityIntentBackup=" + this.f + ", wakeType=" + this.g + ", authenType=" + this.h + ", instrumentationName=" + this.i + ", cmd=" + this.j + ", delaySecTime=" + this.k + '}';
    }
}
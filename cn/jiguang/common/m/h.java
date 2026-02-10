package cn.jiguang.common.m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

public final class h extends g {
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: cn.jiguang.common.m.h.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public h[] newArray(int i) {
            return new h[i];
        }
    };
    private final String[] a;

    private h(Parcel parcel) {
        super(parcel);
        this.a = parcel.createStringArray();
    }

    private h(String str) {
        super(str);
        this.a = this.b.split("\\s+");
    }

    public static h a(int i) {
        return new h(String.format(Locale.ENGLISH, "/proc/%d/stat", Integer.valueOf(i)));
    }

    public String a() {
        return this.a[1].replace("(", "").replace(")", "");
    }

    public char b() {
        return this.a[2].charAt(0);
    }

    public int c() {
        return Integer.parseInt(this.a[7]);
    }

    public long d() {
        return Long.parseLong(this.a[13]);
    }

    public long e() {
        return Long.parseLong(this.a[14]);
    }

    public long f() {
        return Long.parseLong(this.a[15]);
    }

    public long g() {
        return Long.parseLong(this.a[16]);
    }

    public long h() {
        return Long.parseLong(this.a[17]);
    }

    public long i() {
        return Long.parseLong(this.a[19]);
    }

    public long j() {
        return Long.parseLong(this.a[21]);
    }

    public long k() {
        return Long.parseLong(this.a[22]);
    }

    public int l() {
        return Integer.parseInt(this.a[39]);
    }

    public int m() {
        return Integer.parseInt(this.a[40]);
    }

    @Override // cn.jiguang.common.m.g, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringArray(this.a);
    }
}
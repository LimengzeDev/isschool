package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* compiled from: MobileUpdateStrategy.java */
public final class cd extends cg {
    private Context b;
    private boolean d;
    private int e;
    private int f;
    private String a = "iKey";
    private int g = 0;

    public cd(Context context, boolean z, int i, int i2, String str) {
        a(context, z, i, i2, str, 0);
    }

    public cd(Context context, boolean z, int i, int i2, String str, int i3) {
        a(context, z, i, i2, str, i3);
    }

    private void a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.b = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.a = str;
        this.g = i3;
    }

    @Override // com.loc.cg
    public final void a(int i) {
        if (o.o(this.b) == 1) {
            return;
        }
        String a = x.a(System.currentTimeMillis(), "yyyyMMdd");
        String a2 = al.a(this.b, this.a);
        if (!TextUtils.isEmpty(a2)) {
            String[] split = a2.split("\\|");
            if (split == null || split.length < 2) {
                al.b(this.b, this.a);
            } else if (a.equals(split[0])) {
                i += Integer.parseInt(split[1]);
            }
        }
        Context context = this.b;
        String str = this.a;
        al.a(context, str, a + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i);
    }

    @Override // com.loc.cg
    protected final boolean a() {
        if (o.o(this.b) == 1) {
            return true;
        }
        if (this.d) {
            String a = al.a(this.b, this.a);
            if (TextUtils.isEmpty(a)) {
                return true;
            }
            String[] split = a.split("\\|");
            if (split != null && split.length >= 2) {
                return !x.a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f;
            }
            al.b(this.b, this.a);
            return true;
        }
        return false;
    }

    @Override // com.loc.cg
    public final int b() {
        int i;
        int i2 = Integer.MAX_VALUE;
        if ((o.o(this.b) != 1 && (i = this.e) > 0) || ((i = this.g) > 0 && i < Integer.MAX_VALUE)) {
            i2 = i;
        }
        return this.c != null ? Math.max(i2, this.c.b()) : i2;
    }
}
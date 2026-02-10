package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserView;

/* compiled from: MobileUpdateStrategy.java */
public final class dv extends dy {
    private Context b;
    private boolean d;
    private int e;
    private int f;
    private String a = "iKey";
    private int g = 0;

    public dv(Context context, boolean z, int i, int i2, String str, int i3) {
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

    @Override // com.amap.api.col.s.dy
    protected final boolean a() {
        if (bm.n(this.b) == 1) {
            return true;
        }
        if (this.d) {
            String a = ch.a(this.b, this.a);
            if (TextUtils.isEmpty(a)) {
                return true;
            }
            String[] split = a.split("\\|");
            if (split != null && split.length >= 2) {
                return !bu.a(System.currentTimeMillis(), "yyyyMMdd").equals(split[0]) || Integer.parseInt(split[1]) < this.f;
            }
            ch.b(this.b, this.a);
            return true;
        }
        return false;
    }

    @Override // com.amap.api.col.s.dy
    public final int b() {
        int i;
        int n = bm.n(this.b);
        int i2 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        if ((n != 1 && (i = this.e) > 0) || ((i = this.g) > 0 && i < Integer.MAX_VALUE)) {
            i2 = i;
        }
        return this.c != null ? Math.max(i2, this.c.b()) : i2;
    }

    @Override // com.amap.api.col.s.dy
    public final void a(int i) {
        if (bm.n(this.b) == 1) {
            return;
        }
        String a = bu.a(System.currentTimeMillis(), "yyyyMMdd");
        String a2 = ch.a(this.b, this.a);
        if (!TextUtils.isEmpty(a2)) {
            String[] split = a2.split("\\|");
            if (split == null || split.length < 2) {
                ch.b(this.b, this.a);
            } else if (a.equals(split[0])) {
                i += Integer.parseInt(split[1]);
            }
        }
        Context context = this.b;
        String str = this.a;
        ch.a(context, str, a + "|" + i);
    }
}
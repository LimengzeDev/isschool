package com.xiaomi.push;

import android.os.Bundle;
import java.util.Objects;

public class fr extends fp {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private a f497a;

    /* renamed from: a  reason: collision with other field name */
    private b f498a;
    private String b;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public fr(b bVar) {
        this.f498a = b.available;
        this.b = null;
        this.a = Integer.MIN_VALUE;
        this.f497a = null;
        a(bVar);
    }

    public fr(Bundle bundle) {
        super(bundle);
        this.f498a = b.available;
        this.b = null;
        this.a = Integer.MIN_VALUE;
        this.f497a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f498a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f497a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    @Override // com.xiaomi.push.fp
    public Bundle a() {
        Bundle a2 = super.a();
        b bVar = this.f498a;
        if (bVar != null) {
            a2.putString("ext_pres_type", bVar.toString());
        }
        String str = this.b;
        if (str != null) {
            a2.putString("ext_pres_status", str);
        }
        int i = this.a;
        if (i != Integer.MIN_VALUE) {
            a2.putInt("ext_pres_prio", i);
        }
        a aVar = this.f497a;
        if (aVar != null && aVar != a.available) {
            a2.putString("ext_pres_mode", this.f497a.toString());
        }
        return a2;
    }

    public void a(b bVar) {
        Objects.requireNonNull(bVar, "Type cannot be null");
        this.f498a = bVar;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(int i) {
        if (i < -128 || i > 128) {
            throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
        }
        this.a = i;
    }

    public void a(a aVar) {
        this.f497a = aVar;
    }

    @Override // com.xiaomi.push.fp
    /* renamed from: a */
    public String mo397a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(fy.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(fy.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(fy.a(k()));
            sb.append("\"");
        }
        if (this.f498a != null) {
            sb.append(" type=\"");
            sb.append(this.f498a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.b != null) {
            sb.append("<status>");
            sb.append(fy.a(this.b));
            sb.append("</status>");
        }
        if (this.a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.a);
            sb.append("</priority>");
        }
        a aVar = this.f497a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f497a);
            sb.append("</show>");
        }
        sb.append(o());
        ft a2 = a();
        if (a2 != null) {
            sb.append(a2.m401a());
        }
        sb.append("</presence>");
        return sb.toString();
    }
}
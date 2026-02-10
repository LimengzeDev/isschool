package com.xiaomi.push;

import android.os.Bundle;
import com.xckj.base.Constant.BlockConstant;
import java.util.HashMap;
import java.util.Map;

public class fn extends fp {
    private a a;

    /* renamed from: a  reason: collision with other field name */
    private final Map<String, String> f488a;

    public String b() {
        return null;
    }

    public fn() {
        this.a = a.a;
        this.f488a = new HashMap();
    }

    public fn(Bundle bundle) {
        super(bundle);
        this.a = a.a;
        this.f488a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    public synchronized void a(Map<String, String> map) {
        this.f488a.putAll(map);
    }

    /* renamed from: a  reason: collision with other method in class */
    public a m396a() {
        return this.a;
    }

    public void a(a aVar) {
        if (aVar == null) {
            this.a = a.a;
        } else {
            this.a = aVar;
        }
    }

    @Override // com.xiaomi.push.fp
    public Bundle a() {
        Bundle a2 = super.a();
        a aVar = this.a;
        if (aVar != null) {
            a2.putString("ext_iq_type", aVar.toString());
        }
        return a2;
    }

    @Override // com.xiaomi.push.fp
    /* renamed from: a  reason: collision with other method in class */
    public String mo397a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(fy.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(fy.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(fy.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f488a.entrySet()) {
            sb.append(fy.a(entry.getKey()));
            sb.append("=\"");
            sb.append(fy.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.a == null) {
            sb.append("type=\"get\">");
        } else {
            sb.append("type=\"");
            sb.append(m396a());
            sb.append("\">");
        }
        String b = b();
        if (b != null) {
            sb.append(b);
        }
        sb.append(o());
        ft a2 = a();
        if (a2 != null) {
            sb.append(a2.m401a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public static final a a = new a("get");
        public static final a b = new a("set");
        public static final a c = new a(BlockConstant.KEY_BLOCK_RESULT);
        public static final a d = new a("error");
        public static final a e = new a("command");

        /* renamed from: a  reason: collision with other field name */
        private String f489a;

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        private a(String str) {
            this.f489a = str;
        }

        public String toString() {
            return this.f489a;
        }
    }
}